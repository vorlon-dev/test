package io.ktor.http.cio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.container.MdtaMetadataEntry;
import io.ktor.http.ContentDisposition;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.PartData;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.DeprecationKt;
import io.ktor.utils.p007io.InternalAPI;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.dc0;
import p000.fa0;
import p000.i44;
import p000.kh0;
import p000.l91;
import p000.lk0;
import p000.pl3;
import p000.qa0;
import p000.si0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public final class CIOMultipartDataBase implements MultiPartData, qa0 {
    private final fa0 coroutineContext;
    private final pl3 events;
    private PartData previousPart;

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$eventToData$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.CIOMultipartDataBase", m6770f = "CIOMultipartDataBase.kt", m6771l = {62}, m6772m = "eventToData")
    public static final class C19581 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19581(Continuation<? super C19581> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.eventToData(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$partToData$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.CIOMultipartDataBase", m6770f = "CIOMultipartDataBase.kt", m6771l = {MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT, 82}, m6772m = "partToData")
    public static final class C19591 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19591(Continuation<? super C19591> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.partToData(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPart$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.CIOMultipartDataBase", m6770f = "CIOMultipartDataBase.kt", m6771l = {39, 45}, m6772m = "readPart")
    public static final class C19601 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19601(Continuation<? super C19601> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.readPart(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.CIOMultipartDataBase", m6770f = "CIOMultipartDataBase.kt", m6771l = {51, 52}, m6772m = "readPartSuspend")
    public static final class C19611 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C19611(Continuation<? super C19611> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.readPartSuspend(this);
        }
    }

    public CIOMultipartDataBase(fa0 fa0Var, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j) {
        fa0Var.getClass();
        byteReadChannel.getClass();
        charSequence.getClass();
        this.coroutineContext = fa0Var;
        this.events = MultipartKt.parseMultipart(this, byteReadChannel, charSequence, l, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eventToData(MultipartEvent multipartEvent, Continuation<? super PartData> continuation) {
        C19581 c19581;
        if (continuation instanceof C19581) {
            c19581 = (C19581) continuation;
            int i = c19581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19581.label = i - Integer.MIN_VALUE;
            } else {
                c19581 = new C19581(continuation);
            }
        } else {
            c19581 = new C19581(continuation);
        }
        Object objPartToData = c19581.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19581.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objPartToData);
                if (!(multipartEvent instanceof MultipartEvent.MultipartPart)) {
                    multipartEvent.release();
                    return null;
                }
                c19581.L$0 = multipartEvent;
                c19581.label = 1;
                objPartToData = partToData((MultipartEvent.MultipartPart) multipartEvent, c19581);
                if (objPartToData == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objPartToData);
            }
            return (PartData) objPartToData;
        } catch (Throwable th) {
            multipartEvent.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object partToData(final MultipartEvent.MultipartPart multipartPart, Continuation<? super PartData> continuation) throws Exception {
        C19591 c19591;
        final MultipartEvent.MultipartPart multipartPart2;
        HttpHeadersMap httpHeadersMap;
        i44 i44Var;
        if (continuation instanceof C19591) {
            c19591 = (C19591) continuation;
            int i = c19591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19591.label = i - Integer.MIN_VALUE;
            } else {
                c19591 = new C19591(continuation);
            }
        } else {
            c19591 = new C19591(continuation);
        }
        Object objAwait = c19591.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19591.label;
        final int i3 = 2;
        final int i4 = 1;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objAwait);
            lk0 headers = multipartPart.getHeaders();
            c19591.L$0 = multipartPart;
            c19591.label = 1;
            objAwait = headers.await(c19591);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            multipartPart = (MultipartEvent.MultipartPart) c19591.L$0;
            AbstractC2425a.m6890b(objAwait);
        } else {
            if (i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpHeadersMap = (HttpHeadersMap) c19591.L$1;
            multipartPart2 = (MultipartEvent.MultipartPart) c19591.L$0;
            AbstractC2425a.m6890b(objAwait);
        }
        i44Var = (i44) objAwait;
        try {
            final int i5 = 0;
            PartData.FormItem formItem = new PartData.FormItem(DeprecationKt.readText(i44Var), new l91() { // from class: lu
                @Override // p000.l91
                public final Object invoke() {
                    int i6 = i5;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart2;
                    switch (i6) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new CIOHeaders(httpHeadersMap));
            dc0.m2972M(i44Var, null);
            return formItem;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                dc0.m2972M(i44Var, th);
                throw th2;
            }
        }
        HttpHeadersMap httpHeadersMap2 = (HttpHeadersMap) objAwait;
        CharSequence charSequence = httpHeadersMap2.get("Content-Disposition");
        ContentDisposition contentDisposition = charSequence != null ? ContentDisposition.Companion.parse(charSequence.toString()) : null;
        String strParameter = contentDisposition != null ? contentDisposition.parameter(ContentDisposition.Parameters.FileName) : null;
        ByteReadChannel body = multipartPart.getBody();
        if (strParameter != null) {
            return new PartData.FileItem(new l91() { // from class: lu
                @Override // p000.l91
                public final Object invoke() {
                    int i6 = i4;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart;
                    switch (i6) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new l91() { // from class: lu
                @Override // p000.l91
                public final Object invoke() {
                    int i6 = i3;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart;
                    switch (i6) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new CIOHeaders(httpHeadersMap2));
        }
        c19591.L$0 = multipartPart;
        c19591.L$1 = httpHeadersMap2;
        c19591.label = 2;
        Object remaining = ByteReadChannelOperationsKt.readRemaining(body, c19591);
        if (remaining != coroutine_suspended) {
            multipartPart2 = multipartPart;
            httpHeadersMap = httpHeadersMap2;
            objAwait = remaining;
            i44Var = (i44) objAwait;
            final int i6 = 0;
            PartData.FormItem formItem2 = new PartData.FormItem(DeprecationKt.readText(i44Var), new l91() { // from class: lu
                @Override // p000.l91
                public final Object invoke() {
                    int i7 = i6;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart2;
                    switch (i7) {
                        case 0:
                            return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart3);
                        case 1:
                            return multipartPart3.getBody();
                        default:
                            return CIOMultipartDataBase.partToData$lambda$6(multipartPart3);
                    }
                }
            }, new CIOHeaders(httpHeadersMap));
            dc0.m2972M(i44Var, null);
            return formItem2;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partToData$lambda$4$lambda$3(MultipartEvent.MultipartPart multipartPart) {
        multipartPart.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partToData$lambda$6(MultipartEvent.MultipartPart multipartPart) {
        multipartPart.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045 A[Catch: s00 -> 0x0055, PHI: r7
  0x0045: PHI (r7v2 java.lang.Object) = (r7v6 java.lang.Object), (r7v1 java.lang.Object) binds: [B:20:0x0042, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {s00 -> 0x0055, blocks: (B:12:0x0029, B:25:0x0050, B:19:0x003a, B:22:0x0045, B:16:0x0033), top: B:29:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004d -> B:25:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readPartSuspend(kotlin.coroutines.Continuation<? super io.ktor.http.content.PartData> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.http.cio.CIOMultipartDataBase.C19611
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase.C19611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.AbstractC2425a.m6890b(r7)     // Catch: p000.s00 -> L55
            goto L50
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L33:
            kotlin.AbstractC2425a.m6890b(r7)     // Catch: p000.s00 -> L55
            goto L45
        L37:
            kotlin.AbstractC2425a.m6890b(r7)
        L3a:
            pl3 r7 = r6.events     // Catch: p000.s00 -> L55
            r0.label = r5     // Catch: p000.s00 -> L55
            java.lang.Object r7 = r7.receive(r0)     // Catch: p000.s00 -> L55
            if (r7 != r1) goto L45
            goto L4f
        L45:
            io.ktor.http.cio.MultipartEvent r7 = (io.ktor.http.cio.MultipartEvent) r7     // Catch: p000.s00 -> L55
            r0.label = r4     // Catch: p000.s00 -> L55
            java.lang.Object r7 = r6.eventToData(r7, r0)     // Catch: p000.s00 -> L55
            if (r7 != r1) goto L50
        L4f:
            return r1
        L50:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7     // Catch: p000.s00 -> L55
            if (r7 == 0) goto L3a
            return r7
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.readPartSuspend(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (r6 == r1) goto L30;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0065 -> B:31:0x0068). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.MultiPartData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object readPart(kotlin.coroutines.Continuation<? super io.ktor.http.content.PartData> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase.C19601
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase.C19601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.AbstractC2425a.m6890b(r6)
            return r6
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L33:
            kotlin.AbstractC2425a.m6890b(r6)
            goto L68
        L37:
            kotlin.AbstractC2425a.m6890b(r6)
            io.ktor.http.content.PartData r6 = r5.previousPart
            if (r6 == 0) goto L47
            l91 r6 = r6.getDispose()
            if (r6 == 0) goto L47
            r6.invoke()
        L47:
            pl3 r6 = r5.events
            java.lang.Object r6 = r6.mo7874b()
            java.lang.Object r6 = p000.C1334dx.m3230b(r6)
            io.ktor.http.cio.MultipartEvent r6 = (io.ktor.http.cio.MultipartEvent) r6
            if (r6 != 0) goto L5f
            r0.label = r3
            java.lang.Object r5 = r5.readPartSuspend(r0)
            if (r5 != r1) goto L5e
            goto L67
        L5e:
            return r5
        L5f:
            r0.label = r4
            java.lang.Object r6 = r5.eventToData(r6, r0)
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            io.ktor.http.content.PartData r6 = (io.ktor.http.content.PartData) r6
            if (r6 == 0) goto L47
            r5.previousPart = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.readPart(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ CIOMultipartDataBase(fa0 fa0Var, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j, int i, si0 si0Var) {
        this(fa0Var, byteReadChannel, charSequence, l, (i & 16) != 0 ? PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j);
    }
}
