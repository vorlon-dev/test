package p000;

/* JADX INFO: renamed from: fi */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1442fi implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C1442fi f5060a = new C1442fi();

    /* JADX INFO: renamed from: b */
    public static final dy0 f5061b = dy0.m3237a("batteryLevel");

    /* JADX INFO: renamed from: c */
    public static final dy0 f5062c = dy0.m3237a("batteryVelocity");

    /* JADX INFO: renamed from: d */
    public static final dy0 f5063d = dy0.m3237a("proximityOn");

    /* JADX INFO: renamed from: e */
    public static final dy0 f5064e = dy0.m3237a("orientation");

    /* JADX INFO: renamed from: f */
    public static final dy0 f5065f = dy0.m3237a("ramUsed");

    /* JADX INFO: renamed from: g */
    public static final dy0 f5066g = dy0.m3237a("diskUsed");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        oc0 oc0Var = (oc0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f5061b, ((C2706qk) oc0Var).f14214a);
        C2706qk c2706qk = (C2706qk) oc0Var;
        n13Var.mo7614e(f5062c, c2706qk.f14215b);
        n13Var.mo7613d(f5063d, c2706qk.f14216c);
        n13Var.mo7614e(f5064e, c2706qk.f14217d);
        n13Var.mo7616g(f5065f, c2706qk.f14218e);
        n13Var.mo7616g(f5066g, c2706qk.f14219f);
    }
}
