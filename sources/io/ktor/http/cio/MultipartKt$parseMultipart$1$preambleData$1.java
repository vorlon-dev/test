package io.ktor.http.cio;

import io.ktor.utils.p007io.CountedByteReadChannel;
import io.ktor.utils.p007io.WriterScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1496gu;
import p000.ba1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1", m6770f = "Multipart.kt", m6771l = {207, 208}, m6772m = "invokeSuspend")
public final class MultipartKt$parseMultipart$1$preambleData$1 extends pa4 implements ba1 {
    final /* synthetic */ CountedByteReadChannel $countedInput;
    final /* synthetic */ C1496gu $firstBoundary;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1$preambleData$1(C1496gu c1496gu, CountedByteReadChannel countedByteReadChannel, Continuation<? super MultipartKt$parseMultipart$1$preambleData$1> continuation) {
        super(2, continuation);
        this.$firstBoundary = c1496gu;
        this.$countedInput = countedByteReadChannel;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultipartKt$parseMultipart$1$preambleData$1 multipartKt$parseMultipart$1$preambleData$1 = new MultipartKt$parseMultipart$1$preambleData$1(this.$firstBoundary, this.$countedInput, continuation);
        multipartKt$parseMultipart$1$preambleData$1.L$0 = obj;
        return multipartKt$parseMultipart$1$preambleData$1;
    }

    @Override // p000.ba1
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((MultipartKt$parseMultipart$1$preambleData$1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r11.flushAndClose(r10) == r0) goto L15;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.AbstractC2425a.m6890b(r12)
            goto L4f
        L13:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r11)
            return r2
        L19:
            java.lang.Object r1 = r11.L$0
            io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.p007io.WriterScope) r1
            kotlin.AbstractC2425a.m6890b(r12)
            r10 = r11
            goto L40
        L22:
            kotlin.AbstractC2425a.m6890b(r12)
            java.lang.Object r12 = r11.L$0
            r1 = r12
            io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.p007io.WriterScope) r1
            gu r5 = r11.$firstBoundary
            io.ktor.utils.io.CountedByteReadChannel r6 = r11.$countedInput
            io.ktor.utils.io.ByteWriteChannel r7 = r1.getChannel()
            r11.L$0 = r1
            r11.label = r4
            r8 = 8193(0x2001, double:4.048E-320)
            r10 = r11
            java.lang.Object r11 = io.ktor.http.cio.MultipartKt.access$parsePreambleImpl(r5, r6, r7, r8, r10)
            if (r11 != r0) goto L40
            goto L4e
        L40:
            io.ktor.utils.io.ByteWriteChannel r11 = r1.getChannel()
            r10.L$0 = r2
            r10.label = r3
            java.lang.Object r11 = r11.flushAndClose(r10)
            if (r11 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
