package io.ktor.utils.p007io;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ml3;
import p000.uk3;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SinkByteWriteChannel implements ByteWriteChannel {
    static final /* synthetic */ AtomicReferenceFieldUpdater closed$FU = AtomicReferenceFieldUpdater.newUpdater(SinkByteWriteChannel.class, Object.class, "closed");
    private final y34 buffer;
    volatile /* synthetic */ Object closed;

    public SinkByteWriteChannel(uk3 uk3Var) {
        uk3Var.getClass();
        this.closed = null;
        this.buffer = new ml3(uk3Var);
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public void cancel(Throwable th) {
        CloseToken closed = th == null ? CloseTokenKt.getCLOSED() : new CloseToken(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = closed$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, closed) && atomicReferenceFieldUpdater.get(this) == null) {
        }
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Object flush(Continuation<? super Unit> continuation) {
        getWriteBuffer().flush();
        return Unit.INSTANCE;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Object flushAndClose(Continuation<? super Unit> continuation) {
        getWriteBuffer().flush();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = closed$FU;
        CloseToken closed = CloseTokenKt.getCLOSED();
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, closed)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Throwable getClosedCause() {
        CloseToken closeToken = (CloseToken) this.closed;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public y34 getWriteBuffer() throws Throwable {
        if (!isClosedForWrite()) {
            return this.buffer;
        }
        Throwable closedCause = getClosedCause();
        if (closedCause == null) {
            throw new IOException("Channel is closed for write");
        }
        throw closedCause;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public boolean isClosedForWrite() {
        return this.closed != null;
    }

    @InternalAPI
    public static /* synthetic */ void getWriteBuffer$annotations() {
    }
}
