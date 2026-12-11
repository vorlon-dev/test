package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.ByteReadPacketKt;
import java.nio.ByteBuffer;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.g36;
import p000.i44;
import p000.kh0;
import p000.rd2;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LookAheadSuspendSession {
    private final ByteReadChannel channel;

    /* JADX INFO: renamed from: io.ktor.utils.io.LookAheadSuspendSession$awaitAtLeast$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.LookAheadSuspendSession", m6770f = "LookAheadSession.kt", m6771l = {42}, m6772m = "awaitAtLeast")
    public static final class C20961 extends z80 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C20961(Continuation<? super C20961> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LookAheadSuspendSession.this.awaitAtLeast(0, this);
        }
    }

    public LookAheadSuspendSession(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.channel = byteReadChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteBuffer request$lambda$0(i44 i44Var) {
        i44Var.getClass();
        return ByteBuffer.wrap(g36.m4030p(i44Var, -1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitAtLeast(int i, Continuation<? super Boolean> continuation) {
        C20961 c20961;
        if (continuation instanceof C20961) {
            c20961 = (C20961) continuation;
            int i2 = c20961.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20961.label = i2 - Integer.MIN_VALUE;
            } else {
                c20961 = new C20961(continuation);
            }
        } else {
            c20961 = new C20961(continuation);
        }
        Object obj = c20961.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20961.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            if (ByteReadPacketKt.getRemaining(this.channel.getReadBuffer()) >= i) {
                return Boolean.TRUE;
            }
            ByteReadChannel byteReadChannel = this.channel;
            c20961.I$0 = i;
            c20961.label = 1;
            if (byteReadChannel.awaitContent(i, c20961) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c20961.I$0;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(ByteReadPacketKt.getRemaining(this.channel.getReadBuffer()) >= ((long) i));
    }

    public final void consumed(int i) {
        ByteReadPacketKt.discard(this.channel.getReadBuffer(), i);
    }

    public final ByteBuffer request(int i, int i2) {
        if (ByteReadPacketKt.getRemaining(this.channel.getReadBuffer()) < i2 + i) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ByteReadPacketKt.preview(this.channel.getReadBuffer(), new rd2(4));
        if (i > 0) {
            byteBuffer.position(byteBuffer.position() + i);
        }
        return byteBuffer;
    }
}
