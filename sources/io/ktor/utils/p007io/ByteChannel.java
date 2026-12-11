package io.ktor.utils.p007io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.C2757rs;
import p000.C2891uv;
import p000.a34;
import p000.ba0;
import p000.dc0;
import p000.i44;
import p000.kh0;
import p000.l91;
import p000.n91;
import p000.nz1;
import p000.si0;
import p000.uz1;
import p000.vz1;
import p000.y34;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannel implements ByteReadChannel, BufferedByteWriteChannel {
    volatile /* synthetic */ Object _closedCause;
    private final C2757rs _readBuffer;
    private final C2757rs _writeBuffer;
    private final boolean autoFlush;
    private final C2757rs flushBuffer;
    private final Object flushBufferMutex;
    private volatile int flushBufferSize;
    volatile /* synthetic */ Object suspensionSlot;
    static final /* synthetic */ AtomicReferenceFieldUpdater suspensionSlot$FU = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "suspensionSlot");
    static final /* synthetic */ AtomicReferenceFieldUpdater _closedCause$FU = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "_closedCause");

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannel$awaitContent$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteChannel", m6770f = "ByteChannel.kt", m6771l = {284}, m6772m = "awaitContent")
    public static final class C20461 extends z80 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20461(Continuation<? super C20461> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannel.this.awaitContent(0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannel$flush$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteChannel", m6770f = "ByteChannel.kt", m6771l = {284}, m6772m = "flush")
    public static final class C20471 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20471(Continuation<? super C20471> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannel.this.flush(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannel$flushAndClose$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteChannel", m6770f = "ByteChannel.kt", m6771l = {128}, m6772m = "flushAndClose")
    public static final class C20481 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20481(Continuation<? super C20481> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannel.this.flushAndClose(this);
        }
    }

    public ByteChannel(boolean z) {
        this.autoFlush = z;
        this.flushBuffer = new C2757rs();
        this.flushBufferMutex = new Object();
        this.suspensionSlot = Slot.Empty.INSTANCE;
        this._readBuffer = new C2757rs();
        this._writeBuffer = new C2757rs();
        this._closedCause = null;
    }

    private final void closeSlot(Throwable th) {
        Slot slot = (Slot) suspensionSlot$FU.getAndSet(this, th != null ? new Slot.Closed(th) : Slot.Companion.getCLOSED());
        if (slot instanceof Slot.Task) {
            ((Slot.Task) slot).resume(th);
        }
    }

    private final void moveFlushToReadBuffer() {
        synchronized (this.flushBufferMutex) {
            this.flushBuffer.mo4811k(this._readBuffer);
            this.flushBufferSize = 0;
            Unit unit = Unit.INSTANCE;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if (slot instanceof Slot.Write) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = suspensionSlot$FU;
            Slot.Empty empty = Slot.Empty.INSTANCE;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, slot, empty)) {
                if (atomicReferenceFieldUpdater.get(this) != slot) {
                    return;
                }
            }
            ((Slot.Task) slot).resume();
        }
    }

    private final <Expected extends Slot.Task> void resumeSlot() {
        nz1.m7895K();
        throw null;
    }

    private final <TaskType extends Slot.Task> Object sleepWhile(n91 n91Var, l91 l91Var, Continuation<? super Unit> continuation) {
        while (((Boolean) l91Var.invoke()).booleanValue()) {
            C2891uv c2891uv = new C2891uv(1, uz1.intercepted(continuation));
            c2891uv.m10478r();
            Slot.Task task = (Slot.Task) n91Var.invoke(c2891uv);
            Slot slot = (Slot) this.suspensionSlot;
            if (!(slot instanceof Slot.Closed)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = suspensionSlot$FU;
                do {
                    if (!atomicReferenceFieldUpdater.compareAndSet(this, slot, task)) {
                    }
                } while (atomicReferenceFieldUpdater.get(this) == slot);
                task.resume();
                Unit unit = Unit.INSTANCE;
                if (c2891uv.m10477q() == vz1.getCOROUTINE_SUSPENDED()) {
                    continuation.getClass();
                }
            }
            nz1.m7895K();
            throw null;
        }
        return Unit.INSTANCE;
    }

    private final <TaskType extends Slot.Task> void trySuspend(TaskType tasktype, l91 l91Var) {
        Slot slot = (Slot) this.suspensionSlot;
        if (!(slot instanceof Slot.Closed)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = suspensionSlot$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, slot, tasktype)) {
                if (atomicReferenceFieldUpdater.get(this) != slot) {
                    tasktype.resume();
                    return;
                }
            }
        }
        nz1.m7895K();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p007io.ByteReadChannel
    public Object awaitContent(int i, Continuation<? super Boolean> continuation) throws Throwable {
        C20461 c20461;
        ByteChannel byteChannel;
        Slot slot;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Slot.Empty empty;
        Object objM10477q;
        if (continuation instanceof C20461) {
            c20461 = (C20461) continuation;
            int i2 = c20461.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20461.label = i2 - Integer.MIN_VALUE;
            } else {
                c20461 = new C20461(continuation);
            }
        } else {
            c20461 = new C20461(continuation);
        }
        Object obj = c20461.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20461.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(this);
            if (this._readBuffer.f14975c >= i) {
                return Boolean.TRUE;
            }
            byteChannel = this;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c20461.I$0;
            byteChannel = (ByteChannel) c20461.L$0;
            AbstractC2425a.m6890b(obj);
        }
        do {
            long j = i;
            if (((long) this.flushBufferSize) + this._readBuffer.f14975c >= j || this._closedCause != null) {
                if (this._readBuffer.f14975c < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                    moveFlushToReadBuffer();
                }
                return Boolean.valueOf(this._readBuffer.f14975c >= j);
            }
            c20461.L$0 = byteChannel;
            c20461.I$0 = i;
            c20461.label = 1;
            C2891uv c2891uv = new C2891uv(1, uz1.intercepted(c20461));
            c2891uv.m10478r();
            Slot.Read read = new Slot.Read(c2891uv);
            Slot slot2 = (Slot) byteChannel.suspensionSlot;
            boolean z = slot2 instanceof Slot.Closed;
            if (z) {
                if (slot2 instanceof Slot.Read) {
                    Slot.Task task = (Slot.Task) slot2;
                    task.resume(new ConcurrentIOException(read.taskName(), task.getCreated()));
                } else if (slot2 instanceof Slot.Task) {
                    ((Slot.Task) slot2).resume();
                } else if (z) {
                    read.resume(((Slot.Closed) slot2).getCause());
                } else if (!nz1.m7903b(slot2, Slot.Empty.INSTANCE)) {
                    C0522cg.m1945e();
                    return null;
                }
                if (((long) this.flushBufferSize) + this._readBuffer.f14975c < j) {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Read) {
                        atomicReferenceFieldUpdater = suspensionSlot$FU;
                        empty = Slot.Empty.INSTANCE;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                    }
                } else {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Read) {
                        atomicReferenceFieldUpdater = suspensionSlot$FU;
                        empty = Slot.Empty.INSTANCE;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                    }
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = suspensionSlot$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(byteChannel, slot2, read)) {
                        if (slot2 instanceof Slot.Read) {
                            Slot.Task task2 = (Slot.Task) slot2;
                            task2.resume(new ConcurrentIOException(read.taskName(), task2.getCreated()));
                        } else if (slot2 instanceof Slot.Task) {
                            ((Slot.Task) slot2).resume();
                        } else if (z) {
                            read.resume(((Slot.Closed) slot2).getCause());
                        } else if (!nz1.m7903b(slot2, Slot.Empty.INSTANCE)) {
                            C0522cg.m1945e();
                            return null;
                        }
                        if (((long) this.flushBufferSize) + this._readBuffer.f14975c < j || this._closedCause != null) {
                            slot = (Slot) byteChannel.suspensionSlot;
                            if (slot instanceof Slot.Read) {
                                atomicReferenceFieldUpdater = suspensionSlot$FU;
                                empty = Slot.Empty.INSTANCE;
                                do {
                                    if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                        ((Slot.Task) slot).resume();
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                            }
                        }
                    } else if (atomicReferenceFieldUpdater2.get(byteChannel) != slot2) {
                        read.resume();
                    }
                }
            }
            objM10477q = c2891uv.m10477q();
            vz1.getCOROUTINE_SUSPENDED();
        } while (objM10477q != coroutine_suspended);
        return coroutine_suspended;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public void cancel(Throwable th) {
        if (this._closedCause != null) {
            return;
        }
        CloseToken closeToken = new CloseToken(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closedCause$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, closeToken) && atomicReferenceFieldUpdater.get(this) == null) {
        }
        closeSlot(CloseToken.wrapCause$default(closeToken, null, 1, null));
    }

    @Override // io.ktor.utils.p007io.BufferedByteWriteChannel
    public void close() {
        flushWriteBuffer();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closedCause$FU;
        CloseToken closed = CloseTokenKt.getCLOSED();
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, closed)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return;
            }
        }
        closeSlot(null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Object flush(Continuation<? super Unit> continuation) throws Throwable {
        C20471 c20471;
        ByteChannel byteChannel;
        Slot slot;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Slot.Empty empty;
        if (continuation instanceof C20471) {
            c20471 = (C20471) continuation;
            int i = c20471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20471.label = i - Integer.MIN_VALUE;
            } else {
                c20471 = new C20471(continuation);
            }
        } else {
            c20471 = new C20471(continuation);
        }
        Object obj = c20471.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20471.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(this);
            flushWriteBuffer();
            if (this.flushBufferSize < 1048576) {
                return Unit.INSTANCE;
            }
            byteChannel = this;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteChannel = (ByteChannel) c20471.L$0;
            AbstractC2425a.m6890b(obj);
        }
        while (this.flushBufferSize >= 1048576 && this._closedCause == null) {
            c20471.L$0 = byteChannel;
            c20471.label = 1;
            C2891uv c2891uv = new C2891uv(1, uz1.intercepted(c20471));
            c2891uv.m10478r();
            Slot.Write write = new Slot.Write(c2891uv);
            Slot slot2 = (Slot) byteChannel.suspensionSlot;
            boolean z = slot2 instanceof Slot.Closed;
            if (z) {
                if (slot2 instanceof Slot.Write) {
                    Slot.Task task = (Slot.Task) slot2;
                    task.resume(new ConcurrentIOException(write.taskName(), task.getCreated()));
                } else if (slot2 instanceof Slot.Task) {
                    ((Slot.Task) slot2).resume();
                } else if (z) {
                    write.resume(((Slot.Closed) slot2).getCause());
                } else if (!nz1.m7903b(slot2, Slot.Empty.INSTANCE)) {
                    C0522cg.m1945e();
                    return null;
                }
                if (this.flushBufferSize >= 1048576) {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Write) {
                        atomicReferenceFieldUpdater = suspensionSlot$FU;
                        empty = Slot.Empty.INSTANCE;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                    }
                } else {
                    slot = (Slot) byteChannel.suspensionSlot;
                    if (slot instanceof Slot.Write) {
                        atomicReferenceFieldUpdater = suspensionSlot$FU;
                        empty = Slot.Empty.INSTANCE;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                ((Slot.Task) slot).resume();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                    }
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = suspensionSlot$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(byteChannel, slot2, write)) {
                        if (slot2 instanceof Slot.Write) {
                            Slot.Task task2 = (Slot.Task) slot2;
                            task2.resume(new ConcurrentIOException(write.taskName(), task2.getCreated()));
                        } else if (slot2 instanceof Slot.Task) {
                            ((Slot.Task) slot2).resume();
                        } else if (z) {
                            write.resume(((Slot.Closed) slot2).getCause());
                        } else if (!nz1.m7903b(slot2, Slot.Empty.INSTANCE)) {
                            C0522cg.m1945e();
                            return null;
                        }
                        if (this.flushBufferSize >= 1048576 || this._closedCause != null) {
                            slot = (Slot) byteChannel.suspensionSlot;
                            if (slot instanceof Slot.Write) {
                                atomicReferenceFieldUpdater = suspensionSlot$FU;
                                empty = Slot.Empty.INSTANCE;
                                do {
                                    if (atomicReferenceFieldUpdater.compareAndSet(byteChannel, slot, empty)) {
                                        ((Slot.Task) slot).resume();
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(byteChannel) == slot);
                            }
                        }
                    } else if (atomicReferenceFieldUpdater2.get(byteChannel) != slot2) {
                        write.resume();
                    }
                }
            }
            Object objM10477q = c2891uv.m10477q();
            vz1.getCOROUTINE_SUSPENDED();
            if (objM10477q == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public Object flushAndClose(Continuation<? super Unit> continuation) {
        C20481 c20481;
        if (continuation instanceof C20481) {
            c20481 = (C20481) continuation;
            int i = c20481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20481.label = i - Integer.MIN_VALUE;
            } else {
                c20481 = new C20481(continuation);
            }
        } else {
            c20481 = new C20481(continuation);
        }
        Object obj = c20481.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20481.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                c20481.label = 1;
                if (flush(c20481) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            Result.m12273constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m12273constructorimpl(new Result.Failure(th));
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closedCause$FU;
        CloseToken closed = CloseTokenKt.getCLOSED();
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, closed)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return Unit.INSTANCE;
            }
        }
        closeSlot(null);
        return Unit.INSTANCE;
    }

    @Override // io.ktor.utils.p007io.BufferedByteWriteChannel
    @InternalAPI
    public void flushWriteBuffer() {
        if (this._writeBuffer.mo4810e()) {
            return;
        }
        synchronized (this.flushBufferMutex) {
            C2757rs c2757rs = this._writeBuffer;
            int i = (int) c2757rs.f14975c;
            this.flushBuffer.mo7530r(c2757rs);
            this.flushBufferSize += i;
            Unit unit = Unit.INSTANCE;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if (slot instanceof Slot.Read) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = suspensionSlot$FU;
            Slot.Empty empty = Slot.Empty.INSTANCE;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, slot, empty)) {
                if (atomicReferenceFieldUpdater.get(this) != slot) {
                    return;
                }
            }
            ((Slot.Task) slot).resume();
        }
    }

    public final boolean getAutoFlush() {
        return this.autoFlush;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public Throwable getClosedCause() {
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public i44 getReadBuffer() throws Throwable {
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            closeToken.throwOrNull(ByteChannel$readBuffer$1.INSTANCE);
        }
        if (this._readBuffer.mo4810e()) {
            moveFlushToReadBuffer();
        }
        return this._readBuffer;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public y34 getWriteBuffer() throws ClosedWriteChannelException {
        CloseToken closeToken;
        if (isClosedForWrite() && ((closeToken = (CloseToken) this._closedCause) == null || closeToken.throwOrNull(ByteChannel$writeBuffer$1.INSTANCE) == null)) {
            throw new ClosedWriteChannelException(null, 1, null);
        }
        return this._writeBuffer;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public boolean isClosedForRead() {
        if (getClosedCause() == null) {
            return isClosedForWrite() && this.flushBufferSize == 0 && this._readBuffer.mo4810e();
        }
        return true;
    }

    @Override // io.ktor.utils.p007io.ByteWriteChannel
    public boolean isClosedForWrite() {
        return this._closedCause != null;
    }

    public String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Slot {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Closed implements Slot {
            private final Throwable cause;

            public Closed(Throwable th) {
                this.cause = th;
            }

            public static /* synthetic */ Closed copy$default(Closed closed, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    th = closed.cause;
                }
                return closed.copy(th);
            }

            public final Throwable component1() {
                return this.cause;
            }

            public final Closed copy(Throwable th) {
                return new Closed(th);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Closed) && nz1.m7903b(this.cause, ((Closed) obj).cause);
            }

            public final Throwable getCause() {
                return this.cause;
            }

            public int hashCode() {
                Throwable th = this.cause;
                if (th == null) {
                    return 0;
                }
                return th.hashCode();
            }

            public String toString() {
                return "Closed(cause=" + this.cause + ')';
            }
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Empty implements Slot {
            public static final Empty INSTANCE = new Empty();

            private Empty() {
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            public int hashCode() {
                return -231472095;
            }

            public String toString() {
                return "Empty";
            }
        }

        static Closed getCLOSED() {
            return Companion.getCLOSED();
        }

        /* JADX INFO: renamed from: getRESUME-d1pmJ48, reason: not valid java name */
        static Object m12248getRESUMEd1pmJ48() {
            return Companion.m12250getRESUMEd1pmJ48();
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Read implements Task {
            private final Continuation<Unit> continuation;
            private Throwable created;

            /* JADX WARN: Multi-variable type inference failed */
            public Read(Continuation<? super Unit> continuation) {
                continuation.getClass();
                this.continuation = continuation;
                if (ByteChannel_jvmKt.getDEVELOPMENT_MODE()) {
                    int iHashCode = getContinuation().hashCode();
                    AbstractC2606oe.m8084g(16);
                    String string = Integer.toString(iHashCode, 16);
                    string.getClass();
                    Throwable th = new Throwable("ReadTask 0x".concat(string));
                    dc0.m3000p0(th);
                    setCreated(th);
                }
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public Continuation<Unit> getContinuation() {
                return this.continuation;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public Throwable getCreated() {
                return this.created;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume() {
                Task.DefaultImpls.resume(this);
            }

            public void setCreated(Throwable th) {
                this.created = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public String taskName() {
                return "read";
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume(Throwable th) {
                Task.DefaultImpls.resume(this, th);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Write implements Task {
            private final Continuation<Unit> continuation;
            private Throwable created;

            /* JADX WARN: Multi-variable type inference failed */
            public Write(Continuation<? super Unit> continuation) {
                continuation.getClass();
                this.continuation = continuation;
                if (ByteChannel_jvmKt.getDEVELOPMENT_MODE()) {
                    int iHashCode = getContinuation().hashCode();
                    AbstractC2606oe.m8084g(16);
                    String string = Integer.toString(iHashCode, 16);
                    string.getClass();
                    Throwable th = new Throwable("WriteTask 0x".concat(string));
                    dc0.m3000p0(th);
                    setCreated(th);
                }
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public Continuation<Unit> getContinuation() {
                return this.continuation;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public Throwable getCreated() {
                return this.created;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume() {
                Task.DefaultImpls.resume(this);
            }

            public void setCreated(Throwable th) {
                this.created = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public String taskName() {
                return "write";
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume(Throwable th) {
                Task.DefaultImpls.resume(this, th);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Closed CLOSED = new Closed(null);
            private static final Object RESUME = Result.m12273constructorimpl(Unit.INSTANCE);

            private Companion() {
            }

            public final Closed getCLOSED() {
                return CLOSED;
            }

            /* JADX INFO: renamed from: getRESUME-d1pmJ48, reason: not valid java name */
            public final Object m12250getRESUMEd1pmJ48() {
                return RESUME;
            }

            public static /* synthetic */ void getCLOSED$annotations() {
            }

            /* JADX INFO: renamed from: getRESUME-d1pmJ48$annotations, reason: not valid java name */
            public static /* synthetic */ void m12249getRESUMEd1pmJ48$annotations() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public interface Task extends Slot {
            Continuation<Unit> getContinuation();

            Throwable getCreated();

            void resume();

            void resume(Throwable th);

            String taskName();

            /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
            public static final class DefaultImpls {
                public static void resume(Task task, Throwable th) {
                    task.getContinuation().resumeWith(th != null ? ba0.m1370i(th) : Slot.Companion.m12250getRESUMEd1pmJ48());
                }

                public static /* synthetic */ void resume$default(Task task, Throwable th, int i, Object obj) {
                    if (obj != null) {
                        a34.m138k("Super calls with default arguments not supported in this target, function: resume");
                        return;
                    }
                    if ((i & 1) != 0) {
                        th = null;
                    }
                    task.resume(th);
                }

                public static void resume(Task task) {
                    task.getContinuation().resumeWith(Slot.Companion.m12250getRESUMEd1pmJ48());
                }
            }
        }
    }

    private static /* synthetic */ void getFlushBufferMutex$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getReadBuffer$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void getWriteBuffer$annotations() {
    }

    public ByteChannel() {
        this(false, 1, null);
    }

    public /* synthetic */ ByteChannel(boolean z, int i, si0 si0Var) {
        this((i & 1) != 0 ? false : z);
    }
}
