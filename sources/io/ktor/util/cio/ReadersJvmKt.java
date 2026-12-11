package io.ktor.util.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.p007io.InternalAPI;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.n91;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReadersJvmKt {

    /* JADX INFO: renamed from: io.ktor.util.cio.ReadersJvmKt$pass$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.cio.ReadersJvmKt", m6770f = "ReadersJvm.kt", m6771l = {19}, m6772m = "pass")
    public static final class C20361 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20361(Continuation<? super C20361> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadersJvmKt.pass(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0057 -> B:20:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @io.ktor.utils.p007io.InternalAPI
    public static final java.lang.Object pass(io.ktor.utils.p007io.ByteReadChannel r5, java.nio.ByteBuffer r6, p000.n91 r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.util.cio.ReadersJvmKt.C20361
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.util.cio.ReadersJvmKt$pass$1 r0 = (io.ktor.util.cio.ReadersJvmKt.C20361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.util.cio.ReadersJvmKt$pass$1 r0 = new io.ktor.util.cio.ReadersJvmKt$pass$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.L$2
            n91 r5 = (p000.n91) r5
            java.lang.Object r6 = r0.L$1
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.p007io.ByteReadChannel) r7
            kotlin.AbstractC2425a.m6890b(r8)
            r4 = r7
            r7 = r5
            r5 = r4
            goto L5a
        L38:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L3f:
            kotlin.AbstractC2425a.m6890b(r8)
        L42:
            boolean r8 = r5.isClosedForRead()
            if (r8 != 0) goto L61
            r6.clear()
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r8 = io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.readAvailable(r5, r6, r0)
            if (r8 != r1) goto L5a
            return r1
        L5a:
            r6.flip()
            r7.invoke(r6)
            goto L42
        L61:
            java.lang.Throwable r5 = r5.getClosedCause()
            if (r5 != 0) goto L6a
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.cio.ReadersJvmKt.pass(io.ktor.utils.io.ByteReadChannel, java.nio.ByteBuffer, n91, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @InternalAPI
    private static final Object pass$$forInline(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, n91 n91Var, Continuation<? super Unit> continuation) throws Throwable {
        while (!byteReadChannel.isClosedForRead()) {
            byteBuffer.clear();
            ByteReadChannelOperations_jvmKt.readAvailable(byteReadChannel, byteBuffer, continuation);
            byteBuffer.flip();
            n91Var.invoke(byteBuffer);
        }
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
            return Unit.INSTANCE;
        }
        throw closedCause;
    }
}
