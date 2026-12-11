package p000;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ws3 implements w52, Serializable {
    public static final vs3 Companion = new vs3();

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater f18533c = AtomicReferenceFieldUpdater.newUpdater(ws3.class, Object.class, "b");

    /* JADX INFO: renamed from: a */
    public volatile l91 f18534a;

    /* JADX INFO: renamed from: b */
    public volatile Object f18535b;

    @Override // p000.w52
    public final Object getValue() {
        Object obj = this.f18535b;
        jg1 jg1Var = jg1.f8427f;
        if (obj != jg1Var) {
            return obj;
        }
        l91 l91Var = this.f18534a;
        if (l91Var != null) {
            Object objInvoke = l91Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18533c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jg1Var, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != jg1Var) {
                }
            }
            this.f18534a = null;
            return objInvoke;
        }
        return this.f18535b;
    }

    @Override // p000.w52
    public final boolean isInitialized() {
        return this.f18535b != jg1.f8427f;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
