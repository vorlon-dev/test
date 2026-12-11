package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class im0 implements fp1, ep1, io1, jp1 {

    /* JADX INFO: renamed from: a */
    public final g60 f7301a;

    /* JADX INFO: renamed from: b */
    public final ym1 f7302b;

    /* JADX INFO: renamed from: c */
    public final ro1 f7303c;

    /* JADX INFO: renamed from: d */
    public final xn1 f7304d;

    /* JADX INFO: renamed from: e */
    public final kp1 f7305e;

    /* JADX INFO: renamed from: f */
    public final fr2 f7306f;

    public im0(g60 g60Var, ym1 ym1Var, ro1 ro1Var, xn1 xn1Var, kp1 kp1Var) {
        g60Var.getClass();
        ym1Var.getClass();
        ro1Var.getClass();
        xn1Var.getClass();
        kp1Var.getClass();
        this.f7301a = g60Var;
        this.f7302b = ym1Var;
        this.f7303c = ro1Var;
        this.f7304d = xn1Var;
        this.f7305e = kp1Var;
        this.f7306f = new fr2();
    }

    @Override // p000.io1
    /* JADX INFO: renamed from: a */
    public final void mo2906a(boolean z) {
        m4966c();
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
    }

    /* JADX INFO: renamed from: c */
    public final void m4966c() {
        ((a94) this.f7305e).f169e.m10336a();
        xd4.m11264f(true, new hm0(this, null));
    }

    @Override // p000.jp1
    /* JADX INFO: renamed from: h */
    public final void mo4967h(hp1 hp1Var, gm2 gm2Var) {
        hp1Var.getClass();
        gm2Var.getClass();
        if (gm2Var.f6022b.equals("optedIn") && nz1.m7903b(gm2Var.f6025e, Boolean.TRUE) && !this.f7304d.mo2010i()) {
            xd4.m11264f(true, new gm0(this, null));
        }
    }

    @Override // p000.jp1
    /* JADX INFO: renamed from: k */
    public final void mo4968k(hp1 hp1Var) {
        hp1Var.getClass();
    }

    @Override // p000.jp1
    /* JADX INFO: renamed from: l */
    public final void mo4969l(hp1 hp1Var) {
        hp1Var.getClass();
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        e60 e60Var = (e60) fm2Var;
        e60Var.getClass();
        str.getClass();
        if (str.equals("HYDRATE")) {
            ((uu2) this.f7302b).m10459c(e60Var.getNotificationChannels());
            m4966c();
        }
    }

    @Override // p000.fp1
    public final void start() {
        this.f7301a.f17448b.mo237d(this);
        xn1 xn1Var = this.f7304d;
        xn1Var.mo2008g(this);
        a94 a94Var = (a94) this.f7305e;
        a94Var.mo237d(this);
        if (xn1Var.mo2010i()) {
            b94 b94Var = ((dj3) a94Var.f169e.m10336a()).f8260a;
            if (b94Var.getId().length() != 0 && b94Var.getStatus() == o94.SUBSCRIBED) {
                return;
            }
            m4966c();
        }
    }
}
