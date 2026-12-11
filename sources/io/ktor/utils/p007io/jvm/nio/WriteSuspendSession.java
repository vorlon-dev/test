package io.ktor.utils.p007io.jvm.nio;

import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.core.OutputArraysJVMKt;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import p000.kh0;
import p000.y34;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WriteSuspendSession {
    private final ByteBuffer byteBuffer;
    private final ByteWriteChannel channel;

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.jvm.nio.WriteSuspendSession", m6770f = "WriteSuspendSession.kt", m6771l = {30, 32}, m6772m = "written")
    public static final class C21021 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C21021(Continuation<? super C21021> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WriteSuspendSession.this.written(0, this);
        }
    }

    public WriteSuspendSession(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        this.channel = byteWriteChannel;
        this.byteBuffer = ByteBuffer.allocate(8192);
    }

    public final ByteWriteChannel getChannel() {
        return this.channel;
    }

    public final ByteBuffer request(int i) {
        return this.byteBuffer;
    }

    public final void tryAwait(int i) {
        y34 writeBuffer = this.channel.getWriteBuffer();
        ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.getClass();
        OutputArraysJVMKt.writeByteBuffer(writeBuffer, byteBuffer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r4.flush(r5) == r0) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object written(int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r5 = r6 instanceof io.ktor.utils.p007io.jvm.nio.WriteSuspendSession.C21021
            if (r5 == 0) goto L13
            r5 = r6
            io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1 r5 = (io.ktor.utils.p007io.jvm.nio.WriteSuspendSession.C21021) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.label = r0
            goto L18
        L13:
            io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1 r5 = new io.ktor.utils.io.jvm.nio.WriteSuspendSession$written$1
            r5.<init>(r6)
        L18:
            java.lang.Object r6 = r5.result
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2c
            kotlin.AbstractC2425a.m6890b(r6)
            goto L5f
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r4)
            r4 = 0
            return r4
        L33:
            kotlin.AbstractC2425a.m6890b(r6)
            goto L4f
        L37:
            kotlin.AbstractC2425a.m6890b(r6)
            java.nio.ByteBuffer r6 = r4.byteBuffer
            r6.flip()
            io.ktor.utils.io.ByteWriteChannel r6 = r4.channel
            java.nio.ByteBuffer r1 = r4.byteBuffer
            r1.getClass()
            r5.label = r3
            java.lang.Object r6 = io.ktor.utils.p007io.ByteWriteChannelOperations_jvmKt.writeFully(r6, r1, r5)
            if (r6 != r0) goto L4f
            goto L5e
        L4f:
            java.nio.ByteBuffer r6 = r4.byteBuffer
            r6.clear()
            io.ktor.utils.io.ByteWriteChannel r4 = r4.channel
            r5.label = r2
            java.lang.Object r4 = r4.flush(r5)
            if (r4 != r0) goto L5f
        L5e:
            return r0
        L5f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.jvm.nio.WriteSuspendSession.written(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
