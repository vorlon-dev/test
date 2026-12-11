package io.ktor.utils.p007io.locks;

import io.ktor.utils.p007io.InternalAPI;
import java.util.concurrent.locks.ReentrantLock;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SynchronizedKt {
    @InternalAPI
    public static final ReentrantLock reentrantLock() {
        return new ReentrantLock();
    }

    @InternalAPI
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m12269synchronized(Object obj, l91 l91Var) {
        T t;
        obj.getClass();
        l91Var.getClass();
        synchronized (obj) {
            t = (T) l91Var.invoke();
        }
        return t;
    }

    @InternalAPI
    public static final <T> T withLock(ReentrantLock reentrantLock, l91 l91Var) {
        reentrantLock.getClass();
        l91Var.getClass();
        reentrantLock.lock();
        try {
            return (T) l91Var.invoke();
        } finally {
            reentrantLock.unlock();
        }
    }

    @InternalAPI
    public static /* synthetic */ void ReentrantLock$annotations() {
    }

    @InternalAPI
    public static /* synthetic */ void SynchronizedObject$annotations() {
    }
}
