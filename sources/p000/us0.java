package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class us0 extends at0 {

    /* JADX INFO: renamed from: a */
    public final String f17154a;

    /* JADX INFO: renamed from: b */
    public final qm3 f17155b;

    public us0(String str, qm3 qm3Var) {
        this.f17154a = nz1.m7920z(str);
        this.f17155b = qm3Var;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return 8;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        String str = this.f17154a;
        return gq0Var2.m11746m(str) && this.f17155b.mo9293b(gq0Var2.mo6325c(str)).mo4282a();
    }

    public final String toString() {
        return vc4.m10664q("[", this.f17154a, "~=", this.f17155b.toString(), "]");
    }
}
