package io.ktor.utils.p007io.jvm.javaio;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.CloseToken;
import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.C2757rs;
import p000.ba1;
import p000.c22;
import p000.da0;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.h12;
import p000.i44;
import p000.kh0;
import p000.la0;
import p000.pa4;
import p000.qa0;
import p000.vk3;
import p000.vz1;
import p000.xp0;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RawSourceChannel implements ByteReadChannel {
    private final C2757rs buffer;
    private CloseToken closedToken;
    private final fa0 coroutineContext;
    private final f40 job;
    private final fa0 parent;
    private final vk3 source;

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.RawSourceChannel$awaitContent$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.jvm.javaio.RawSourceChannel", m6770f = "Reading.kt", m6771l = {69}, m6772m = "awaitContent")
    public static final class C20991 extends z80 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C20991(Continuation<? super C20991> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RawSourceChannel.this.awaitContent(0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.RawSourceChannel$awaitContent$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.jvm.javaio.RawSourceChannel$awaitContent$2", m6770f = "Reading.kt", m6771l = {}, m6772m = "invokeSuspend")
    public static final class C21002 extends pa4 implements ba1 {
        final /* synthetic */ int $min;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21002(int i, Continuation<? super C21002> continuation) {
            super(2, continuation);
            this.$min = i;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RawSourceChannel.this.new C21002(this.$min, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C21002) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws Exception {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            long atMostTo = 0;
            while (ByteReadPacketKt.getRemaining(RawSourceChannel.this.buffer) < this.$min && atMostTo >= 0) {
                try {
                    atMostTo = RawSourceChannel.this.source.readAtMostTo(RawSourceChannel.this.buffer, Long.MAX_VALUE);
                } catch (EOFException unused) {
                    atMostTo = -1;
                }
            }
            if (atMostTo == -1) {
                RawSourceChannel.this.source.close();
                ((h12) RawSourceChannel.this.getJob()).m4397O();
                RawSourceChannel.this.closedToken = new CloseToken(null);
            }
            return Unit.INSTANCE;
        }
    }

    public RawSourceChannel(vk3 vk3Var, fa0 fa0Var) {
        vk3Var.getClass();
        fa0Var.getClass();
        this.source = vk3Var;
        this.parent = fa0Var;
        this.buffer = new C2757rs();
        h12 h12Var = new h12((f12) fa0Var.get(xp0.f19105d));
        this.job = h12Var;
        this.coroutineContext = fa0Var.plus(h12Var).plus(new la0("RawSourceChannel"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p007io.ByteReadChannel
    public Object awaitContent(int i, Continuation<? super Boolean> continuation) {
        C20991 c20991;
        if (continuation instanceof C20991) {
            c20991 = (C20991) continuation;
            int i2 = c20991.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20991.label = i2 - Integer.MIN_VALUE;
            } else {
                c20991 = new C20991(continuation);
            }
        } else {
            c20991 = new C20991(continuation);
        }
        Object obj = c20991.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20991.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            if (this.closedToken != null) {
                return Boolean.TRUE;
            }
            fa0 fa0Var = this.coroutineContext;
            C21002 c21002 = new C21002(i, null);
            c20991.I$0 = i;
            c20991.label = 1;
            if (ym4.m11678K(fa0Var, c21002, c20991) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c20991.I$0;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(ByteReadPacketKt.getRemaining(this.buffer) >= ((long) i));
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public void cancel(Throwable th) throws Exception {
        String message;
        String message2;
        if (this.closedToken != null) {
            return;
        }
        da0 da0Var = this.job;
        String str = "Channel was cancelled";
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        ((c22) da0Var).cancel(AbstractC3062yw.m11772a(message, th));
        this.source.close();
        if (th != null && (message2 = th.getMessage()) != null) {
            str = message2;
        }
        this.closedToken = new CloseToken(new IOException(str, th));
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public Throwable getClosedCause() {
        CloseToken closeToken = this.closedToken;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    public final fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final f40 getJob() {
        return this.job;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public i44 getReadBuffer() {
        return this.buffer;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public boolean isClosedForRead() {
        return this.closedToken != null && this.buffer.mo4810e();
    }

    @InternalAPI
    public static /* synthetic */ void getReadBuffer$annotations() {
    }
}
