package io.ktor.utils.p007io.pool;

import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PoolKt {
    public static final <T, R> R useBorrowed(ObjectPool<T> objectPool, n91 n91Var) {
        objectPool.getClass();
        n91Var.getClass();
        T tBorrow = objectPool.borrow();
        try {
            return (R) n91Var.invoke(tBorrow);
        } finally {
            objectPool.recycle(tBorrow);
        }
    }

    public static final <T, R> R useInstance(ObjectPool<T> objectPool, n91 n91Var) {
        objectPool.getClass();
        n91Var.getClass();
        T tBorrow = objectPool.borrow();
        try {
            return (R) n91Var.invoke(tBorrow);
        } finally {
            objectPool.recycle(tBorrow);
        }
    }
}
