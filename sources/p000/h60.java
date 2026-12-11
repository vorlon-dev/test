package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h60 implements fp1, ep1 {
    public static final C1510a Companion = new C1510a(null);

    /* JADX INFO: renamed from: a */
    public final g60 f6384a;

    /* JADX INFO: renamed from: b */
    public final ho1 f6385b;

    /* JADX INFO: renamed from: c */
    public final kp1 f6386c;

    public h60(g60 g60Var, ho1 ho1Var, kp1 kp1Var) {
        g60Var.getClass();
        ho1Var.getClass();
        kp1Var.getClass();
        this.f6384a = g60Var;
        this.f6385b = ho1Var;
        this.f6386c = kp1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4432a() {
        String appId = ((e60) this.f6384a.m10556a()).getAppId();
        if (appId.length() == 0) {
            return;
        }
        xd4.m11264f(true, new i60(appId, this, null));
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        if (gm2Var.f6023c.equals("appId")) {
            m4432a();
        }
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        ((e60) fm2Var).getClass();
        str.getClass();
        if (str.equals("NORMAL")) {
            m4432a();
        }
    }

    @Override // p000.fp1
    public final void start() {
        this.f6384a.f17448b.mo237d(this);
        m4432a();
    }

    /* JADX INFO: renamed from: h60$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1510a {
        public /* synthetic */ C1510a(si0 si0Var) {
            this();
        }

        private C1510a() {
        }
    }
}
