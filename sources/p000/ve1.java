package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ve1 extends o92 {

    /* JADX INFO: renamed from: o */
    public static final C1570ih f17617o = new C1570ih(1);

    /* JADX INFO: renamed from: f */
    public final te1 f17618f;

    /* JADX INFO: renamed from: g */
    public final c61 f17619g;

    /* JADX INFO: renamed from: h */
    public p92 f17620h;

    /* JADX INFO: renamed from: i */
    public o92 f17621i;

    /* JADX INFO: renamed from: j */
    public p92 f17622j;

    /* JADX INFO: renamed from: k */
    public o92 f17623k;

    /* JADX INFO: renamed from: l */
    public x60 f17624l;

    /* JADX INFO: renamed from: m */
    public m92 f17625m;

    /* JADX INFO: renamed from: n */
    public boolean f17626n;

    public ve1(c61 c61Var) {
        te1 te1Var = new te1(this);
        this.f17618f = te1Var;
        this.f17621i = te1Var;
        this.f17623k = te1Var;
        this.f17619g = c61Var;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: b */
    public final boolean mo8010b() {
        return m10674g().mo8010b();
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: c */
    public final void mo4462c(j64 j64Var) {
        m10674g().mo4462c(j64Var);
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: d */
    public final void mo6502d(l92 l92Var) {
        m10674g().mo6502d(l92Var);
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: e */
    public final void mo4463e() {
        m10674g().mo4463e();
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: f */
    public final void mo4464f() {
        this.f17623k.mo4464f();
        this.f17621i.mo4464f();
    }

    /* JADX INFO: renamed from: g */
    public final o92 m10674g() {
        o92 o92Var = this.f17623k;
        return o92Var == this.f17618f ? this.f17621i : o92Var;
    }

    /* JADX INFO: renamed from: h */
    public final void m10675h() {
        this.f17619g.mo1844I(this.f17624l, this.f17625m);
        this.f17621i.mo4464f();
        this.f17621i = this.f17623k;
        this.f17620h = this.f17622j;
        this.f17623k = this.f17618f;
        this.f17622j = null;
    }

    /* JADX INFO: renamed from: i */
    public final void m10676i(p92 p92Var) {
        jd1.m6448t(p92Var, "newBalancerFactory");
        if (p92Var == this.f17622j) {
            return;
        }
        this.f17623k.mo4464f();
        this.f17623k = this.f17618f;
        this.f17622j = null;
        this.f17624l = x60.f18733a;
        this.f17625m = f17617o;
        if (p92Var == this.f17620h) {
            return;
        }
        ue1 ue1Var = new ue1(this);
        o92 o92VarMo4727b = p92Var.mo4727b(ue1Var);
        ue1Var.f16934p = o92VarMo4727b;
        this.f17623k = o92VarMo4727b;
        this.f17622j = p92Var;
        if (this.f17626n) {
            return;
        }
        m10675h();
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(m10674g(), "delegate");
        return u11VarM9565A.toString();
    }
}
