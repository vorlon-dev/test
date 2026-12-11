package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.uk3;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteWriteChannelSink implements uk3 {
    private final ByteWriteChannel origin;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelSink$close$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteWriteChannelSink$close$1", m6770f = "ByteWriteChannelSink.kt", m6771l = {47}, m6772m = "invokeSuspend")
    public static final class C20891 extends pa4 implements ba1 {
        int label;

        public C20891(Continuation<? super C20891> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteWriteChannelSink.this.new C20891(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C20891) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(ByteWriteChannelSink.this.origin);
                ByteWriteChannel byteWriteChannel = ByteWriteChannelSink.this.origin;
                this.label = 1;
                if (byteWriteChannel.flushAndClose(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelSink$flush$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteWriteChannelSink$flush$1", m6770f = "ByteWriteChannelSink.kt", m6771l = {40}, m6772m = "invokeSuspend")
    public static final class C20901 extends pa4 implements ba1 {
        int label;

        public C20901(Continuation<? super C20901> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteWriteChannelSink.this.new C20901(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C20901) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(ByteWriteChannelSink.this.origin);
                ByteWriteChannel byteWriteChannel = ByteWriteChannelSink.this.origin;
                this.label = 1;
                if (byteWriteChannel.flush(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelSink$write$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteWriteChannelSink$write$1", m6770f = "ByteWriteChannelSink.kt", m6771l = {}, m6772m = "invokeSuspend")
    public static final class C20911 extends pa4 implements ba1 {
        int label;

        public C20911(Continuation<? super C20911> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ByteWriteChannelSink.this.new C20911(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C20911) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            ByteWriteChannelSink.this.flush();
            return Unit.INSTANCE;
        }
    }

    public ByteWriteChannelSink(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        this.origin = byteWriteChannel;
    }

    @Override // p000.uk3, java.lang.AutoCloseable
    public void close() {
        ym4.m11670C(new C20891(null));
    }

    @Override // p000.uk3, java.io.Flushable
    public void flush() {
        ym4.m11670C(new C20901(null));
    }

    @Override // p000.uk3
    public void write(C2757rs c2757rs, long j) throws Throwable {
        c2757rs.getClass();
        ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(this.origin);
        this.origin.getWriteBuffer().write(c2757rs, j);
        ByteWriteChannel byteWriteChannel = this.origin;
        ByteChannel byteChannel = byteWriteChannel instanceof ByteChannel ? (ByteChannel) byteWriteChannel : null;
        if ((byteChannel == null || !byteChannel.getAutoFlush()) && BytePacketBuilderKt.getSize(this.origin.getWriteBuffer()) < 1048576) {
            return;
        }
        ym4.m11670C(new C20911(null));
    }
}
