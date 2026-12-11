package io.ktor.client.request.forms;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.PartData;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.g36;
import p000.h10;
import p000.i44;
import p000.j10;
import p000.kh0;
import p000.n32;
import p000.si0;
import p000.t51;
import p000.y34;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultiPartFormDataContent extends OutgoingContent.WriteChannelContent {
    private final int BODY_OVERHEAD_SIZE;
    private final byte[] BOUNDARY_BYTES;
    private final byte[] LAST_BOUNDARY_BYTES;
    private final int PART_OVERHEAD_SIZE;
    private final String boundary;
    private Long contentLength;
    private final ContentType contentType;
    private final List<PreparedPart> rawParts;

    /* JADX INFO: renamed from: io.ktor.client.request.forms.MultiPartFormDataContent$writeTo$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.request.forms.MultiPartFormDataContent", m6770f = "FormDataContent.kt", m6771l = {124, 125, 126, 131, TsExtractor.TS_STREAM_TYPE_E_AC3, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 142, 146, 146, 146}, m6772m = "writeTo")
    public static final class C19291 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19291(Continuation<? super C19291> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultiPartFormDataContent.this.writeTo(null, this);
        }
    }

    public MultiPartFormDataContent(List<? extends PartData> list, String str, ContentType contentType) throws EOFException {
        PreparedPart channelPart;
        list.getClass();
        str.getClass();
        contentType.getClass();
        this.boundary = str;
        this.contentType = contentType;
        Long l = null;
        byte[] byteArray$default = StringsKt.toByteArray$default(n32.m7633i("--", str, ServerSentEventKt.END_OF_LINE), null, 1, null);
        this.BOUNDARY_BYTES = byteArray$default;
        byte[] byteArray$default2 = StringsKt.toByteArray$default(n32.m7633i("--", str, "--\r\n"), null, 1, null);
        this.LAST_BOUNDARY_BYTES = byteArray$default2;
        this.BODY_OVERHEAD_SIZE = byteArray$default2.length;
        this.PART_OVERHEAD_SIZE = (FormDataContentKt.RN_BYTES.length * 2) + byteArray$default.length;
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        for (PartData partData : list) {
            y34 y34VarBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
            for (Map.Entry<String, List<String>> entry : partData.getHeaders().entries()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                StringBuilder sbM7641q = n32.m7641q(key, ": ");
                sbM7641q.append(h10.m4367I0(value, "; ", null, null, null, 62));
                StringsKt.writeText$default(y34VarBytePacketBuilder, sbM7641q.toString(), 0, 0, (Charset) null, 14, (Object) null);
                BytePacketBuilderKt.writeFully$default(y34VarBytePacketBuilder, FormDataContentKt.RN_BYTES, 0, 0, 6, null);
            }
            Headers headers = partData.getHeaders();
            HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
            String str2 = headers.get(httpHeaders.getContentLength());
            Long lValueOf = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
            if (partData instanceof PartData.FileItem) {
                byte[] bArrM4028n = g36.m4028n(BytePacketBuilderKt.build(y34VarBytePacketBuilder));
                channelPart = new PreparedPart.ChannelPart(bArrM4028n, ((PartData.FileItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) bArrM4028n.length)) : null);
            } else if (partData instanceof PartData.BinaryItem) {
                byte[] bArrM4028n2 = g36.m4028n(BytePacketBuilderKt.build(y34VarBytePacketBuilder));
                channelPart = new PreparedPart.InputPart(bArrM4028n2, ((PartData.BinaryItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) bArrM4028n2.length)) : null);
            } else if (partData instanceof PartData.FormItem) {
                C2757rs c2757rs = new C2757rs();
                StringsKt.writeText$default(c2757rs, ((PartData.FormItem) partData).getValue(), 0, 0, (Charset) null, 14, (Object) null);
                byte[] bArrM4030p = g36.m4030p(c2757rs, -1);
                t51 t51Var = new t51(bArrM4030p);
                if (lValueOf == null) {
                    StringsKt.writeText$default(y34VarBytePacketBuilder, httpHeaders.getContentLength() + ": " + bArrM4030p.length, 0, 0, (Charset) null, 14, (Object) null);
                    BytePacketBuilderKt.writeFully$default(y34VarBytePacketBuilder, FormDataContentKt.RN_BYTES, 0, 0, 6, null);
                }
                byte[] bArrM4028n3 = g36.m4028n(BytePacketBuilderKt.build(y34VarBytePacketBuilder));
                channelPart = new PreparedPart.InputPart(bArrM4028n3, t51Var, Long.valueOf(bArrM4030p.length + this.PART_OVERHEAD_SIZE + bArrM4028n3.length));
            } else {
                if (!(partData instanceof PartData.BinaryChannelItem)) {
                    C0522cg.m1945e();
                    throw null;
                }
                byte[] bArrM4028n4 = g36.m4028n(BytePacketBuilderKt.build(y34VarBytePacketBuilder));
                channelPart = new PreparedPart.ChannelPart(bArrM4028n4, ((PartData.BinaryChannelItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) bArrM4028n4.length)) : null);
            }
            arrayList.add(channelPart);
        }
        this.rawParts = arrayList;
        Long lValueOf2 = 0L;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                l = lValueOf2;
                break;
            }
            Long size = ((PreparedPart) it.next()).getSize();
            if (size == null) {
                break;
            } else if (lValueOf2 != null) {
                lValueOf2 = Long.valueOf(size.longValue() + lValueOf2.longValue());
            } else {
                lValueOf2 = null;
            }
        }
        this.contentLength = l != null ? Long.valueOf(l.longValue() + ((long) this.BODY_OVERHEAD_SIZE)) : l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i44 rawParts$lambda$3$lambda$2(byte[] bArr) {
        C2757rs c2757rs = new C2757rs();
        BytePacketBuilderKt.writeFully$default(c2757rs, bArr, 0, 0, 6, null);
        return c2757rs;
    }

    public final String getBoundary() {
        return this.boundary;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Long getContentLength() {
        return this.contentLength;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType getContentType() {
        return this.contentType;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c7 A[Catch: all -> 0x01b8, TRY_LEAVE, TryCatch #5 {all -> 0x01b8, blocks: (B:47:0x00c1, B:49:0x00c7, B:100:0x01bc), top: B:129:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:63:0x012a, B:65:0x012e, B:70:0x0151, B:77:0x015d, B:79:0x0162, B:90:0x01a2, B:91:0x01a7, B:75:0x0159, B:76:0x015c, B:34:0x008b, B:39:0x009f, B:42:0x00af, B:73:0x0157, B:66:0x013b, B:69:0x014f, B:29:0x0076), top: B:120:0x0025, inners: #3, #8 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0162 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:63:0x012a, B:65:0x012e, B:70:0x0151, B:77:0x015d, B:79:0x0162, B:90:0x01a2, B:91:0x01a7, B:75:0x0159, B:76:0x015c, B:34:0x008b, B:39:0x009f, B:42:0x00af, B:73:0x0157, B:66:0x013b, B:69:0x014f, B:29:0x0076), top: B:120:0x0025, inners: #3, #8 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x017e  */
    /* JADX WARN: Code duplicated, block: B:87:0x019b  */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x005a: MOVE (r7 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:91), block:B:24:0x005a */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x019b -> B:22:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    public java.lang.Object writeTo(io.ktor.utils.p007io.ByteWriteChannel r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.forms.MultiPartFormDataContent.writeTo(io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultiPartFormDataContent(List list, String str, ContentType contentType, int i, si0 si0Var) {
        str = (i & 2) != 0 ? FormDataContentKt.generateBoundary() : str;
        this(list, str, (i & 4) != 0 ? ContentType.MultiPart.INSTANCE.getFormData().withParameter("boundary", str) : contentType);
    }
}
