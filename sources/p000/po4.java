package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class po4 implements w52, Serializable {

    /* JADX INFO: renamed from: a */
    public l91 f13564a;

    /* JADX INFO: renamed from: b */
    public Object f13565b;

    @Override // p000.w52
    public final Object getValue() {
        if (this.f13565b == jg1.f8427f) {
            l91 l91Var = this.f13564a;
            l91Var.getClass();
            this.f13565b = l91Var.invoke();
            this.f13564a = null;
        }
        return this.f13565b;
    }

    @Override // p000.w52
    public final boolean isInitialized() {
        return this.f13565b != jg1.f8427f;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
