package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gl2 extends AbstractC2847tu {

    /* JADX INFO: renamed from: a */
    public final n00 f5999a;

    /* JADX INFO: renamed from: b */
    public final sl2 f6000b;

    /* JADX INFO: renamed from: c */
    public final fl2 f6001c;

    /* JADX INFO: renamed from: d */
    public final C0447av f6002d;

    /* JADX INFO: renamed from: f */
    public final gr3 f6004f;

    /* JADX INFO: renamed from: g */
    public final nz1[] f6005g;

    /* JADX INFO: renamed from: i */
    public j00 f6007i;

    /* JADX INFO: renamed from: j */
    public boolean f6008j;

    /* JADX INFO: renamed from: k */
    public gl0 f6009k;

    /* JADX INFO: renamed from: h */
    public final Object f6006h = new Object();

    /* JADX INFO: renamed from: e */
    public final l80 f6003e = l80.m7109b();

    public gl2(n00 n00Var, sl2 sl2Var, fl2 fl2Var, C0447av c0447av, gr3 gr3Var, nz1[] nz1VarArr) {
        this.f5999a = n00Var;
        this.f6000b = sl2Var;
        this.f6001c = fl2Var;
        this.f6002d = c0447av;
        this.f6004f = gr3Var;
        this.f6005g = nz1VarArr;
    }

    @Override // p000.AbstractC2847tu
    /* JADX INFO: renamed from: a */
    public final void mo4230a(fl2 fl2Var) {
        jd1.m6401A(!this.f6008j, "apply() or fail() already called");
        fl2 fl2Var2 = this.f6001c;
        fl2Var2.m3666d(fl2Var);
        l80 l80Var = this.f6003e;
        l80 l80VarM7110a = l80Var.m7110a();
        try {
            j00 j00VarMo1994a = this.f5999a.mo1994a(this.f6000b, fl2Var2, this.f6002d, this.f6005g);
            l80Var.m7111c(l80VarM7110a);
            m4232c(j00VarMo1994a);
        } catch (Throwable th) {
            l80Var.m7111c(l80VarM7110a);
            throw th;
        }
    }

    @Override // p000.AbstractC2847tu
    /* JADX INFO: renamed from: b */
    public final void mo4231b(j64 j64Var) {
        jd1.m6443o(!j64Var.m6332f(), "Cannot fail with OK status");
        jd1.m6401A(!this.f6008j, "apply() or fail() already called");
        m4232c(new kw0(kf1.m6760h(j64Var), k00.f8817a, this.f6005g));
    }

    /* JADX INFO: renamed from: c */
    public final void m4232c(j00 j00Var) {
        boolean z;
        jd1.m6401A(!this.f6008j, "already finalized");
        this.f6008j = true;
        synchronized (this.f6006h) {
            try {
                if (this.f6007i == null) {
                    this.f6007i = j00Var;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            C3016xu c3016xu = (C3016xu) this.f6004f.f6099b;
            if (c3016xu.f19179b.decrementAndGet() == 0) {
                C3016xu.m11393g(c3016xu);
                return;
            }
            return;
        }
        jd1.m6401A(this.f6009k != null, "delayedStream is null");
        el0 el0VarM4229r = this.f6009k.m4229r(j00Var);
        if (el0VarM4229r != null) {
            el0VarM4229r.run();
        }
        C3016xu c3016xu2 = (C3016xu) this.f6004f.f6099b;
        if (c3016xu2.f19179b.decrementAndGet() == 0) {
            C3016xu.m11393g(c3016xu2);
        }
    }
}
