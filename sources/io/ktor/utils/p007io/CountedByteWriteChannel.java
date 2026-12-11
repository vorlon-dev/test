package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.kh0;
import p000.vz1;
import p000.y34;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CountedByteWriteChannel implements ByteWriteChannel {
    private final ByteWriteChannel delegate;
    private int flushedCount;
    private int initial;

    /* JADX INFO: renamed from: io.ktor.utils.io.CountedByteWriteChannel$flush$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.CountedByteWriteChannel", m6770f = "CountedByteWriteChannel.kt", m6771l = {32}, m6772m = "flush")
    public static final class C20951 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20951(Continuation<? super C20951> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CountedByteWriteChannel.this.flush(this);
        }
    }

    public CountedByteWriteChannel(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        this.delegate = byteWriteChannel;
        this.initial = BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public void cancel(Throwable th) {
        this.delegate.cancel(th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Object flush(Continuation<? super Unit> continuation) {
        C20951 c20951;
        if (continuation instanceof C20951) {
            c20951 = (C20951) continuation;
            int i = c20951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20951.label = i - Integer.MIN_VALUE;
            } else {
                c20951 = new C20951(continuation);
            }
        } else {
            c20951 = new C20951(continuation);
        }
        Object obj = c20951.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20951.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            this.flushedCount = BytePacketBuilderKt.getSize(getWriteBuffer()) + this.flushedCount;
            ByteWriteChannel byteWriteChannel = this.delegate;
            c20951.label = 1;
            if (byteWriteChannel.flush(c20951) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        this.initial = BytePacketBuilderKt.getSize(getWriteBuffer());
        return Unit.INSTANCE;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Object flushAndClose(Continuation<? super Unit> continuation) {
        Object objFlushAndClose = this.delegate.flushAndClose(continuation);
        return objFlushAndClose == vz1.getCOROUTINE_SUSPENDED() ? objFlushAndClose : Unit.INSTANCE;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Throwable getClosedCause() {
        return this.delegate.getClosedCause();
    }

    public final long getTotalBytesWritten() {
        return (BytePacketBuilderKt.getSize(getWriteBuffer()) + this.flushedCount) - this.initial;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public y34 getWriteBuffer() {
        return this.delegate.getWriteBuffer();
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public boolean isClosedForWrite() {
        return this.delegate.isClosedForWrite();
    }

    private static /* synthetic */ void getInitial$annotations() {
    }

    public static /* synthetic */ void getTotalBytesWritten$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getWriteBuffer$annotations() {
    }
}
