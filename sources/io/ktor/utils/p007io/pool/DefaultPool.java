package io.ktor.utils.p007io.pool;

import io.flutter.embedding.android.KeyboardMap;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p000.C0522cg;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DefaultPool<T> implements ObjectPool<T> {
    private static final /* synthetic */ AtomicLongFieldUpdater top$FU = AtomicLongFieldUpdater.newUpdater(DefaultPool.class, "top");
    private final int capacity;
    private final AtomicReferenceArray<T> instances;
    private final int maxIndex;
    private final int[] next;
    private final int shift;
    private volatile /* synthetic */ long top;

    public DefaultPool(int i) {
        this.capacity = i;
        if (i <= 0) {
            C0522cg.m1951k(n32.m7629e(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            C0522cg.m1951k(n32.m7629e(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i * 4) - 1) * 2;
        this.maxIndex = iHighestOneBit;
        this.shift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        this.instances = new AtomicReferenceArray<>(iHighestOneBit + 1);
        this.next = new int[iHighestOneBit + 1];
    }

    private final int popTop() {
        while (true) {
            long j = this.top;
            if (j == 0) {
                return 0;
            }
            long j2 = ((j >> 32) & KeyboardMap.kValueMask) + 1;
            int i = (int) (KeyboardMap.kValueMask & j);
            if (i == 0) {
                return 0;
            }
            DefaultPool<T> defaultPool = this;
            if (top$FU.compareAndSet(defaultPool, j, (j2 << 32) | ((long) this.next[i]))) {
                return i;
            }
            this = defaultPool;
        }
    }

    private final void pushTop(int i) {
        if (i <= 0) {
            C0522cg.m1952l("index should be positive");
            return;
        }
        while (true) {
            long j = this.top;
            long j2 = ((j >> 32) & KeyboardMap.kValueMask) + 1;
            this.next[i] = (int) (KeyboardMap.kValueMask & j);
            DefaultPool<T> defaultPool = this;
            if (top$FU.compareAndSet(defaultPool, j, (j2 << 32) | ((long) i))) {
                return;
            } else {
                this = defaultPool;
            }
        }
    }

    private final T tryPop() {
        int iPopTop = popTop();
        if (iPopTop == 0) {
            return null;
        }
        return this.instances.getAndSet(iPopTop, null);
    }

    private final boolean tryPush(T t) {
        int iIdentityHashCode = ((System.identityHashCode(t) * (-1640531527)) >>> this.shift) + 1;
        for (int i = 0; i < 8; i++) {
            AtomicReferenceArray<T> atomicReferenceArray = this.instances;
            do {
                if (atomicReferenceArray.compareAndSet(iIdentityHashCode, null, t)) {
                    pushTop(iIdentityHashCode);
                    return true;
                }
            } while (atomicReferenceArray.get(iIdentityHashCode) == null);
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = this.maxIndex;
            }
        }
        return false;
    }

    @Override // io.ktor.utils.p007io.pool.ObjectPool
    public final T borrow() {
        T tClearInstance;
        T tTryPop = tryPop();
        return (tTryPop == null || (tClearInstance = clearInstance(tTryPop)) == null) ? produceInstance() : tClearInstance;
    }

    public T clearInstance(T t) {
        t.getClass();
        return t;
    }

    @Override // io.ktor.utils.p007io.pool.ObjectPool, java.lang.AutoCloseable
    public void close() {
        ObjectPool.DefaultImpls.close(this);
    }

    @Override // io.ktor.utils.p007io.pool.ObjectPool
    public final void dispose() {
        while (true) {
            T tTryPop = tryPop();
            if (tTryPop == null) {
                return;
            } else {
                disposeInstance(tTryPop);
            }
        }
    }

    public void disposeInstance(T t) {
        t.getClass();
    }

    @Override // io.ktor.utils.p007io.pool.ObjectPool
    public final int getCapacity() {
        return this.capacity;
    }

    public abstract T produceInstance();

    @Override // io.ktor.utils.p007io.pool.ObjectPool
    public final void recycle(T t) {
        t.getClass();
        validateInstance(t);
        if (tryPush(t)) {
            return;
        }
        disposeInstance(t);
    }

    public void validateInstance(T t) {
        t.getClass();
    }
}
