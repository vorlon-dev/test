package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ap5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f1051e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ qp5 f1052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap5(qp5 qp5Var, boolean z) {
        super(qp5Var, true);
        this.f1051e = z;
        this.f1052f = qp5Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        qm5 qm5Var = this.f1052f.f14316f;
        lh0.m7228k(qm5Var);
        qm5Var.setDataCollectionEnabled(this.f1051e);
    }
}
