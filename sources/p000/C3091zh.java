package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: zh */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3091zh implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C3091zh f20515a = new C3091zh();

    /* JADX INFO: renamed from: b */
    public static final dy0 f20516b = dy0.m3237a("threads");

    /* JADX INFO: renamed from: c */
    public static final dy0 f20517c = dy0.m3237a(Constants.EXCEPTION);

    /* JADX INFO: renamed from: d */
    public static final dy0 f20518d = dy0.m3237a("appExitInfo");

    /* JADX INFO: renamed from: e */
    public static final dy0 f20519e = dy0.m3237a("profilingManagerInfo");

    /* JADX INFO: renamed from: f */
    public static final dy0 f20520f = dy0.m3237a("signal");

    /* JADX INFO: renamed from: g */
    public static final dy0 f20521g = dy0.m3237a("binaries");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        lc0 lc0Var = (lc0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f20516b, ((C1484gk) lc0Var).f5953a);
        C1484gk c1484gk = (C1484gk) lc0Var;
        n13Var.mo7612a(f20517c, c1484gk.f5954b);
        n13Var.mo7612a(f20518d, c1484gk.f5955c);
        n13Var.mo7612a(f20519e, c1484gk.f5956d);
        n13Var.mo7612a(f20520f, c1484gk.f5957e);
        n13Var.mo7612a(f20521g, c1484gk.f5958f);
    }
}
