package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: mh */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2522mh implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C2522mh f10594a = new C2522mh();

    /* JADX INFO: renamed from: b */
    public static final dy0 f10595b = dy0.m3237a("pid");

    /* JADX INFO: renamed from: c */
    public static final dy0 f10596c = dy0.m3237a("processName");

    /* JADX INFO: renamed from: d */
    public static final dy0 f10597d = dy0.m3237a("reasonCode");

    /* JADX INFO: renamed from: e */
    public static final dy0 f10598e = dy0.m3237a("importance");

    /* JADX INFO: renamed from: f */
    public static final dy0 f10599f = dy0.m3237a("pss");

    /* JADX INFO: renamed from: g */
    public static final dy0 f10600g = dy0.m3237a("rss");

    /* JADX INFO: renamed from: h */
    public static final dy0 f10601h = dy0.m3237a(Constants.TIMESTAMP);

    /* JADX INFO: renamed from: i */
    public static final dy0 f10602i = dy0.m3237a("traceFile");

    /* JADX INFO: renamed from: j */
    public static final dy0 f10603j = dy0.m3237a("buildIdMappingForArch");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        xb0 xb0Var = (xb0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7614e(f10595b, ((C2662pj) xb0Var).f13478a);
        C2662pj c2662pj = (C2662pj) xb0Var;
        n13Var.mo7612a(f10596c, c2662pj.f13479b);
        n13Var.mo7614e(f10597d, c2662pj.f13480c);
        n13Var.mo7614e(f10598e, c2662pj.f13481d);
        n13Var.mo7616g(f10599f, c2662pj.f13482e);
        n13Var.mo7616g(f10600g, c2662pj.f13483f);
        n13Var.mo7616g(f10601h, c2662pj.f13484g);
        n13Var.mo7612a(f10602i, c2662pj.f13485h);
        n13Var.mo7612a(f10603j, c2662pj.f13486i);
    }
}
