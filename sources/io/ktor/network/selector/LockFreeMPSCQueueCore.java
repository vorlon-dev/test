package io.ktor.network.selector;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p000.C0522cg;
import p000.ba1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class LockFreeMPSCQueueCore<E> {
    public static final int ADD_CLOSED = 2;
    public static final int ADD_FROZEN = 1;
    public static final int ADD_SUCCESS = 0;
    private static final int CAPACITY_BITS = 30;
    private static final long CLOSED_MASK = 2305843009213693952L;
    private static final int CLOSED_SHIFT = 61;
    private static final long FROZEN_MASK = 1152921504606846976L;
    private static final int FROZEN_SHIFT = 60;
    private static final long HEAD_MASK = 1073741823;
    private static final int HEAD_SHIFT = 0;
    public static final int INITIAL_CAPACITY = 8;
    private static final int MAX_CAPACITY_MASK = 1073741823;
    private static final long TAIL_MASK = 1152921503533105152L;
    private static final int TAIL_SHIFT = 30;
    private final AtomicReferenceArray<Object> array;
    private final int capacity;
    private final int mask;
    private volatile /* synthetic */ Object nextRef = null;
    private volatile /* synthetic */ long stateRef = 0;
    public static final Companion Companion = new Companion(null);
    public static final Object REMOVE_FROZEN = new Object() { // from class: io.ktor.network.selector.LockFreeMPSCQueueCore$Companion$REMOVE_FROZEN$1
        public String toString() {
            return "REMOVE_FROZEN";
        }
    };
    private static final /* synthetic */ AtomicReferenceFieldUpdater nextRef$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, Object.class, "nextRef");
    private static final /* synthetic */ AtomicLongFieldUpdater stateRef$FU = AtomicLongFieldUpdater.newUpdater(LockFreeMPSCQueueCore.class, "stateRef");

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Placeholder {
        public final int index;

        public Placeholder(int i) {
            this.index = i;
        }
    }

    public LockFreeMPSCQueueCore(int i) {
        this.capacity = i;
        int i2 = i - 1;
        this.mask = i2;
        this.array = new AtomicReferenceArray<>(i);
        if (i2 > MAX_CAPACITY_MASK) {
            C0522cg.m1953m("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        C0522cg.m1953m("Check failed.");
        throw null;
    }

    private final LockFreeMPSCQueueCore<E> allocateNextCopy(long j) {
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = new LockFreeMPSCQueueCore<>(this.capacity * 2);
        int i = (int) (HEAD_MASK & j);
        int i2 = (int) ((TAIL_MASK & j) >> 30);
        while (true) {
            int i3 = this.mask;
            if ((i & i3) == (i2 & i3)) {
                lockFreeMPSCQueueCore.stateRef = Companion.m5669wo(j, FROZEN_MASK);
                return lockFreeMPSCQueueCore;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = lockFreeMPSCQueueCore.array;
            int i4 = lockFreeMPSCQueueCore.mask & i;
            Object placeholder = this.array.get(i3 & i);
            if (placeholder == null) {
                placeholder = new Placeholder(i);
            }
            atomicReferenceArray.set(i4, placeholder);
            i++;
        }
    }

    private final LockFreeMPSCQueueCore<E> allocateOrGetNextCopy(long j) {
        while (true) {
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.nextRef;
            if (lockFreeMPSCQueueCore != null) {
                return lockFreeMPSCQueueCore;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = nextRef$FU;
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCoreAllocateNextCopy = allocateNextCopy(j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, lockFreeMPSCQueueCoreAllocateNextCopy) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    private final LockFreeMPSCQueueCore<E> fillPlaceholder(int i, E e) {
        Object obj = this.array.get(this.mask & i);
        if (!(obj instanceof Placeholder) || ((Placeholder) obj).index != i) {
            return null;
        }
        this.array.set(i & this.mask, e);
        return this;
    }

    private final long markFrozen() {
        while (true) {
            long j = this.stateRef;
            if ((j & FROZEN_MASK) != 0) {
                return j;
            }
            long j2 = j | FROZEN_MASK;
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = this;
            if (stateRef$FU.compareAndSet(lockFreeMPSCQueueCore, j, j2)) {
                return j2;
            }
            this = lockFreeMPSCQueueCore;
        }
    }

    private final LockFreeMPSCQueueCore<E> removeSlowPath(int i, int i2) {
        while (true) {
            long j = this.stateRef;
            int i3 = (int) (HEAD_MASK & j);
            if (i3 != i) {
                C0522cg.m1953m("This queue can have only one consumer");
                return null;
            }
            if ((FROZEN_MASK & j) != 0) {
                return this.next();
            }
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = this;
            if (stateRef$FU.compareAndSet(lockFreeMPSCQueueCore, j, Companion.updateHead(j, i2))) {
                lockFreeMPSCQueueCore.array.set(lockFreeMPSCQueueCore.mask & i3, null);
                return null;
            }
            this = lockFreeMPSCQueueCore;
        }
    }

    public final int addLast(E e) {
        e.getClass();
        while (true) {
            long j = this.stateRef;
            if ((3458764513820540928L & j) != 0) {
                return Companion.addFailReason(j);
            }
            int i = (int) (HEAD_MASK & j);
            int i2 = (int) ((TAIL_MASK & j) >> 30);
            int i3 = this.mask;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = this;
            if (stateRef$FU.compareAndSet(lockFreeMPSCQueueCore, j, Companion.updateTail(j, (i2 + 1) & MAX_CAPACITY_MASK))) {
                lockFreeMPSCQueueCore.array.set(lockFreeMPSCQueueCore.mask & i2, e);
                LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCoreFillPlaceholder = lockFreeMPSCQueueCore;
                while ((lockFreeMPSCQueueCoreFillPlaceholder.stateRef & FROZEN_MASK) != 0 && (lockFreeMPSCQueueCoreFillPlaceholder = lockFreeMPSCQueueCoreFillPlaceholder.next().fillPlaceholder(i2, e)) != null) {
                }
                return 0;
            }
            this = lockFreeMPSCQueueCore;
        }
    }

    public final boolean close() {
        while (true) {
            long j = this.stateRef;
            if ((j & CLOSED_MASK) != 0) {
                return true;
            }
            if ((FROZEN_MASK & j) != 0) {
                return false;
            }
            LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCore = this;
            if (stateRef$FU.compareAndSet(lockFreeMPSCQueueCore, j, j | CLOSED_MASK)) {
                return true;
            }
            this = lockFreeMPSCQueueCore;
        }
    }

    public final boolean isEmpty() {
        long j = this.stateRef;
        return ((int) (HEAD_MASK & j)) == ((int) ((j & TAIL_MASK) >> 30));
    }

    public final LockFreeMPSCQueueCore<E> next() {
        return allocateOrGetNextCopy(markFrozen());
    }

    public final Object removeFirstOrNull() {
        Object obj;
        long j = this.stateRef;
        if ((FROZEN_MASK & j) != 0) {
            return REMOVE_FROZEN;
        }
        int i = (int) (HEAD_MASK & j);
        int i2 = (int) ((TAIL_MASK & j) >> 30);
        int i3 = this.mask;
        if ((i2 & i3) == (i & i3) || (obj = this.array.get(i3 & i)) == null || (obj instanceof Placeholder)) {
            return null;
        }
        int i4 = (i + 1) & MAX_CAPACITY_MASK;
        if (stateRef$FU.compareAndSet(this, j, Companion.updateHead(j, i4))) {
            this.array.set(this.mask & i, null);
            return obj;
        }
        LockFreeMPSCQueueCore<E> lockFreeMPSCQueueCoreRemoveSlowPath = this;
        do {
            lockFreeMPSCQueueCoreRemoveSlowPath = lockFreeMPSCQueueCoreRemoveSlowPath.removeSlowPath(i, i4);
        } while (lockFreeMPSCQueueCoreRemoveSlowPath != null);
        return obj;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int addFailReason(long j) {
            return (j & LockFreeMPSCQueueCore.CLOSED_MASK) != 0 ? 2 : 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long updateHead(long j, int i) {
            return m5669wo(j, LockFreeMPSCQueueCore.HEAD_MASK) | ((long) i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long updateTail(long j, int i) {
            return m5669wo(j, LockFreeMPSCQueueCore.TAIL_MASK) | (((long) i) << 30);
        }

        private final <T> T withState(long j, ba1 ba1Var) {
            return (T) ba1Var.invoke(Integer.valueOf((int) (LockFreeMPSCQueueCore.HEAD_MASK & j)), Integer.valueOf((int) ((j & LockFreeMPSCQueueCore.TAIL_MASK) >> 30)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: wo */
        public final long m5669wo(long j, long j2) {
            return j & (~j2);
        }

        private Companion() {
        }
    }
}
