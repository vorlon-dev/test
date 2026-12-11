package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ty3 implements fp1, ap1 {
    public static final C2853a Companion = new C2853a(null);

    /* JADX INFO: renamed from: a */
    public final co1 f16600a;

    /* JADX INFO: renamed from: b */
    public final cp1 f16601b;

    /* JADX INFO: renamed from: c */
    public final g60 f16602c;

    /* JADX INFO: renamed from: d */
    public final mq1 f16603d;

    /* JADX INFO: renamed from: e */
    public final xg3 f16604e;

    /* JADX INFO: renamed from: f */
    public final eo1 f16605f;

    public ty3(co1 co1Var, cp1 cp1Var, g60 g60Var, mq1 mq1Var, xg3 xg3Var, eo1 eo1Var) {
        co1Var.getClass();
        cp1Var.getClass();
        g60Var.getClass();
        mq1Var.getClass();
        xg3Var.getClass();
        eo1Var.getClass();
        this.f16600a = co1Var;
        this.f16601b = cp1Var;
        this.f16602c = g60Var;
        this.f16603d = mq1Var;
        this.f16604e = xg3Var;
        this.f16605f = eo1Var;
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: e */
    public final void mo238e(long j) {
        long j2 = j / 1000;
        if (j2 < 1 || j2 > 86400) {
            String strM7631g = n32.m7631g(j2, "SessionListener.onSessionEnded sending duration of ", " seconds");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, strM7631g, null);
        }
        String appId = ((e60) this.f16602c.m10556a()).getAppId();
        mq1 mq1Var = this.f16603d;
        ((z53) this.f16600a).m11886d(new zj4(appId, ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), j2), false);
        xd4.m11264f(true, new uy3(this, j2, null));
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: f */
    public final void mo239f() {
        wg3 wg3Var = (wg3) this.f16604e.m10556a();
        ve4.f17635a.getClass();
        fm2.m3678D(wg3Var, "timezone", ve4.m10677a(), null, 12);
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: m */
    public final void mo243m() {
        wg3 wg3Var = (wg3) this.f16604e.m10556a();
        ve4.f17635a.getClass();
        fm2.m3678D(wg3Var, "timezone", ve4.m10677a(), null, 12);
        String appId = ((e60) this.f16602c.m10556a()).getAppId();
        mq1 mq1Var = this.f16603d;
        ((z53) this.f16600a).m11886d(new ak4(appId, ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId()), true);
    }

    @Override // p000.fp1
    public final void start() {
        ((kz3) this.f16601b).mo237d(this);
    }

    /* JADX INFO: renamed from: ty3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2853a {
        public /* synthetic */ C2853a(si0 si0Var) {
            this();
        }

        private C2853a() {
        }
    }
}
