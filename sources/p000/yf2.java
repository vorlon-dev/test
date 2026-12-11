package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yf2 extends pd6 {

    /* JADX INFO: renamed from: k */
    public final xf2 f19641k;

    /* JADX INFO: renamed from: l */
    public final u30 f19642l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ eg2 f19643m;

    public yf2(eg2 eg2Var, xf2 xf2Var, pq3 pq3Var) {
        this.f19643m = eg2Var;
        this.f19641k = xf2Var;
        jd1.m6448t(pq3Var, "resolver");
        this.f19642l = pq3Var;
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: D */
    public final void mo8559D(j64 j64Var) {
        jd1.m6443o(!j64Var.m6332f(), "the error status must not be OK");
        this.f19643m.f4359m.execute(new t45(26, this, j64Var));
    }

    @Override // p000.pd6
    /* JADX INFO: renamed from: E */
    public final void mo8560E(kr2 kr2Var) {
        this.f19643m.f4359m.execute(new t45(27, this, kr2Var));
    }
}
