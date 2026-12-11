package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bl0 extends gl0 {

    /* JADX INFO: renamed from: j */
    public final mb3 f1617j;

    /* JADX INFO: renamed from: k */
    public final l80 f1618k = l80.m7109b();

    /* JADX INFO: renamed from: l */
    public final nz1[] f1619l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ cl0 f1620m;

    public bl0(cl0 cl0Var, mb3 mb3Var, nz1[] nz1VarArr) {
        this.f1620m = cl0Var;
        this.f1617j = mb3Var;
        this.f1619l = nz1VarArr;
    }

    @Override // p000.gl0, p000.j00
    /* JADX INFO: renamed from: d */
    public final void mo1516d(eg1 eg1Var) {
        if (Boolean.TRUE.equals(this.f1617j.f10465a.f1118g)) {
            eg1Var.f4309b.add("wait_for_ready");
        }
        super.mo1516d(eg1Var);
    }

    @Override // p000.gl0, p000.j00
    /* JADX INFO: renamed from: f */
    public final void mo1517f(j64 j64Var) {
        super.mo1517f(j64Var);
        synchronized (this.f1620m.f2339b) {
            try {
                cl0 cl0Var = this.f1620m;
                if (cl0Var.f2344g != null) {
                    boolean zRemove = cl0Var.f2346i.remove(this);
                    if (!this.f1620m.m2000g() && zRemove) {
                        cl0 cl0Var2 = this.f1620m;
                        cl0Var2.f2341d.m3045b(cl0Var2.f2343f);
                        cl0 cl0Var3 = this.f1620m;
                        if (cl0Var3.f2347j != null) {
                            cl0Var3.f2341d.m3045b(cl0Var3.f2344g);
                            this.f1620m.f2344g = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1620m.f2341d.m3044a();
    }

    @Override // p000.gl0
    /* JADX INFO: renamed from: q */
    public final void mo1518q(j64 j64Var) {
        for (nz1 nz1Var : this.f1619l) {
            nz1Var.mo7419G(j64Var);
        }
    }
}
