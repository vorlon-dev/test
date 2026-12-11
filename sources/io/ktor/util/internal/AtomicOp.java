package io.ktor.util.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p000.C0522cg;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AtomicOp<T> extends OpDescriptor {
    private static final /* synthetic */ AtomicReferenceFieldUpdater consensus$FU = AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "consensus");
    private volatile /* synthetic */ Object consensus = LockFreeLinkedListKt.NO_DECISION;

    private final Object decide(Object obj) {
        return tryDecide(obj) ? obj : this.consensus;
    }

    public abstract void complete(T t, Object obj);

    public final boolean isDecided() {
        return this.consensus != LockFreeLinkedListKt.NO_DECISION;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.util.internal.OpDescriptor
    public final Object perform(Object obj) {
        Object objDecide = this.consensus;
        if (objDecide == LockFreeLinkedListKt.NO_DECISION) {
            objDecide = decide(prepare(obj));
        }
        complete(obj, objDecide);
        return objDecide;
    }

    public abstract Object prepare(T t);

    public final boolean tryDecide(Object obj) {
        if (obj == LockFreeLinkedListKt.NO_DECISION) {
            C0522cg.m1953m("Check failed.");
            return false;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = consensus$FU;
        Object obj2 = LockFreeLinkedListKt.NO_DECISION;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
            if (atomicReferenceFieldUpdater.get(this) != obj2) {
                return false;
            }
        }
        return true;
    }
}
