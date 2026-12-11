package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.ContentEncoder;
import io.ktor.util.StringValuesKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelKt;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.fa0;
import p000.i62;
import p000.kh0;
import p000.n32;
import p000.pa4;
import p000.qa0;
import p000.tx3;
import p000.vz1;
import p000.w52;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class CompressedWriteChannelResponse extends OutgoingContent.WriteChannelContent {
    private final fa0 coroutineContext;
    private final ContentEncoder encoder;
    private final w52 headers$delegate;
    private final OutgoingContent.WriteChannelContent original;

    /* JADX INFO: renamed from: io.ktor.http.content.CompressedWriteChannelResponse$writeTo$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.content.CompressedWriteChannelResponse$writeTo$2", m6770f = "CompressedContent.kt", m6771l = {94}, m6772m = "invokeSuspend")
    public static final class C19802 extends pa4 implements ba1 {
        final /* synthetic */ ByteWriteChannel $channel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19802(ByteWriteChannel byteWriteChannel, Continuation<? super C19802> continuation) {
            super(2, continuation);
            this.$channel = byteWriteChannel;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19802 c19802 = CompressedWriteChannelResponse.this.new C19802(this.$channel, continuation);
            c19802.L$0 = obj;
            return c19802;
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C19802) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            ByteWriteChannel byteWriteChannel;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byteWriteChannel = (ByteWriteChannel) this.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
                    ByteWriteChannelKt.close(byteWriteChannel);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
                        throw th;
                    } catch (Throwable th3) {
                        ByteWriteChannelKt.close(byteWriteChannel);
                        throw th3;
                    }
                }
            }
            AbstractC2425a.m6890b(obj);
            ByteWriteChannel byteWriteChannelEncode = CompressedWriteChannelResponse.this.getEncoder().encode(this.$channel, ((qa0) this.L$0).getCoroutineContext());
            try {
                OutgoingContent.WriteChannelContent original = CompressedWriteChannelResponse.this.getOriginal();
                this.L$0 = byteWriteChannelEncode;
                this.label = 1;
                if (original.writeTo(byteWriteChannelEncode, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteWriteChannel = byteWriteChannelEncode;
                ByteWriteChannelKt.close(byteWriteChannel);
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                th = th4;
                byteWriteChannel = byteWriteChannelEncode;
                ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
                throw th;
            }
        }
    }

    public CompressedWriteChannelResponse(OutgoingContent.WriteChannelContent writeChannelContent, ContentEncoder contentEncoder, fa0 fa0Var) {
        writeChannelContent.getClass();
        contentEncoder.getClass();
        fa0Var.getClass();
        this.original = writeChannelContent;
        this.encoder = contentEncoder;
        this.coroutineContext = fa0Var;
        this.headers$delegate = tx3.m10190r(i62.f6986b, new C1985a(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Headers headers_delegate$lambda$2(CompressedWriteChannelResponse compressedWriteChannelResponse) {
        String acceptEncoding;
        Headers.Companion companion = Headers.Companion;
        int i = 1;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, i, null);
        StringValuesKt.appendFiltered$default(headersBuilder, compressedWriteChannelResponse.original.getHeaders(), false, new C1986b(i), 2, null);
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        headersBuilder.append(httpHeaders.getContentEncoding(), compressedWriteChannelResponse.encoder.getName());
        String vary = httpHeaders.getVary();
        String str = compressedWriteChannelResponse.original.getHeaders().get(httpHeaders.getVary());
        if (str != null) {
            StringBuilder sbM7641q = n32.m7641q(str, ", ");
            sbM7641q.append(httpHeaders.getAcceptEncoding());
            acceptEncoding = sbM7641q.toString();
        } else {
            acceptEncoding = httpHeaders.getAcceptEncoding();
        }
        headersBuilder.append(vary, acceptEncoding);
        return headersBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean headers_delegate$lambda$2$lambda$1$lambda$0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return !str.equalsIgnoreCase(HttpHeaders.INSTANCE.getContentLength());
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Long getContentLength() {
        Long contentLength = this.original.getContentLength();
        if (contentLength != null) {
            Long lPredictCompressedLength = this.encoder.predictCompressedLength(contentLength.longValue());
            if (lPredictCompressedLength != null && lPredictCompressedLength.longValue() >= 0) {
                return lPredictCompressedLength;
            }
        }
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType getContentType() {
        return this.original.getContentType();
    }

    public final fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final ContentEncoder getEncoder() {
        return this.encoder;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Headers getHeaders() {
        return (Headers) this.headers$delegate.getValue();
    }

    public final OutgoingContent.WriteChannelContent getOriginal() {
        return this.original;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public <T> T getProperty(AttributeKey<T> attributeKey) {
        attributeKey.getClass();
        return (T) this.original.getProperty(attributeKey);
    }

    @Override // io.ktor.http.content.OutgoingContent
    public HttpStatusCode getStatus() {
        return this.original.getStatus();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public <T> void setProperty(AttributeKey<T> attributeKey, T t) {
        attributeKey.getClass();
        this.original.setProperty(attributeKey, t);
    }

    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    public Object writeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.coroutineContext, new C19802(byteWriteChannel, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }
}
