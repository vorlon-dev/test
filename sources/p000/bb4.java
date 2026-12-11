package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bb4 implements w52, Serializable {

    /* JADX INFO: renamed from: a */
    public l91 f1432a;

    /* JADX INFO: renamed from: b */
    public volatile Object f1433b;

    /* JADX INFO: renamed from: c */
    public final Object f1434c;

    public bb4(l91 l91Var) {
        l91Var.getClass();
        this.f1432a = l91Var;
        this.f1433b = jg1.f8427f;
        this.f1434c = this;
    }

    @Override // p000.w52
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f1433b;
        jg1 jg1Var = jg1.f8427f;
        if (obj != jg1Var) {
            return obj;
        }
        synchronized (this.f1434c) {
            objInvoke = this.f1433b;
            if (objInvoke == jg1Var) {
                l91 l91Var = this.f1432a;
                l91Var.getClass();
                objInvoke = l91Var.invoke();
                this.f1433b = objInvoke;
                this.f1432a = null;
            }
        }
        return objInvoke;
    }

    @Override // p000.w52
    public final boolean isInitialized() {
        return this.f1433b != jg1.f8427f;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
