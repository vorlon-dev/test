package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pq3 extends u30 {

    /* JADX INFO: renamed from: Z */
    public static final C2956wf f13587Z = new C2956wf("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* JADX INFO: renamed from: W */
    public final u30 f13588W;

    /* JADX INFO: renamed from: X */
    public final C1489gn f13589X;

    /* JADX INFO: renamed from: Y */
    public final dd0 f13590Y;

    public pq3(rn0 rn0Var, C1489gn c1489gn, dd0 dd0Var) {
        this.f13588W = rn0Var;
        this.f13589X = c1489gn;
        this.f13590Y = dd0Var;
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: B */
    public String mo8925B() {
        return this.f13588W.mo8925B();
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: O */
    public final void mo8926O() {
        this.f13588W.mo8926O();
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: Q */
    public final void mo8927Q() {
        this.f13588W.mo8927Q();
        C1489gn c1489gn = this.f13589X;
        dd0 dd0Var = c1489gn.f6033b;
        dd0Var.m3049f();
        dd0Var.execute(new k61(c1489gn, 10));
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: R */
    public final void mo8928R(pd6 pd6Var) {
        this.f13588W.mo8928R(new oq3(this, pd6Var));
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f13588W, "delegate");
        return u11VarM9565A.toString();
    }
}
