package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: gi */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1482gi implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C1482gi f5922a = new C1482gi();

    /* JADX INFO: renamed from: b */
    public static final dy0 f5923b = dy0.m3237a(Constants.TIMESTAMP);

    /* JADX INFO: renamed from: c */
    public static final dy0 f5924c = dy0.m3237a("type");

    /* JADX INFO: renamed from: d */
    public static final dy0 f5925d = dy0.m3237a("app");

    /* JADX INFO: renamed from: e */
    public static final dy0 f5926e = dy0.m3237a("device");

    /* JADX INFO: renamed from: f */
    public static final dy0 f5927f = dy0.m3237a("log");

    /* JADX INFO: renamed from: g */
    public static final dy0 f5928g = dy0.m3237a("rollouts");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        tc0 tc0Var = (tc0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7616g(f5923b, ((C1318dk) tc0Var).f3745a);
        C1318dk c1318dk = (C1318dk) tc0Var;
        n13Var.mo7612a(f5924c, c1318dk.f3746b);
        n13Var.mo7612a(f5925d, c1318dk.f3747c);
        n13Var.mo7612a(f5926e, c1318dk.f3748d);
        n13Var.mo7612a(f5927f, c1318dk.f3749e);
        n13Var.mo7612a(f5928g, c1318dk.f3750f);
    }
}
