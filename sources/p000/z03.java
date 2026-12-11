package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z03 implements r42 {

    /* JADX INFO: renamed from: a */
    public final r42 f20196a;

    /* JADX INFO: renamed from: b */
    public final xw3 f20197b;

    public z03(r42 r42Var) {
        r42Var.getClass();
        this.f20196a = r42Var;
        this.f20197b = new xw3(r42Var.getDescriptor());
    }

    @Override // p000.r42
    public final Object deserialize(nh0 nh0Var) {
        if (nh0Var.mo3010A()) {
            return nh0Var.mo3031s(this.f20196a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && z03.class == obj.getClass() && nz1.m7903b(this.f20196a, ((z03) obj).f20196a);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return this.f20197b;
    }

    public final int hashCode() {
        return this.f20196a.hashCode();
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, Object obj) {
        if (obj != null) {
            tr0Var.mo10114l(this.f20196a, obj);
        } else {
            tr0Var.mo10113k();
        }
    }
}
