package p000;

import android.os.Build;

/* JADX INFO: renamed from: aj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0036aj implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C0036aj f373a = new C0036aj();

    /* JADX INFO: renamed from: b */
    public static final dy0 f374b = dy0.m3237a("appId");

    /* JADX INFO: renamed from: c */
    public static final dy0 f375c = dy0.m3237a("deviceModel");

    /* JADX INFO: renamed from: d */
    public static final dy0 f376d = dy0.m3237a("sessionSdkVersion");

    /* JADX INFO: renamed from: e */
    public static final dy0 f377e = dy0.m3237a("osVersion");

    /* JADX INFO: renamed from: f */
    public static final dy0 f378f = dy0.m3237a("logEnvironment");

    /* JADX INFO: renamed from: g */
    public static final dy0 f379g = dy0.m3237a("androidAppInfo");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        C3086zc c3086zc = (C3086zc) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f374b, c3086zc.f20424a);
        n13Var.mo7612a(f375c, Build.MODEL);
        n13Var.mo7612a(f376d, "3.0.8");
        n13Var.mo7612a(f377e, Build.VERSION.RELEASE);
        n13Var.mo7612a(f378f, ub2.LOG_ENVIRONMENT_PROD);
        n13Var.mo7612a(f379g, c3086zc.f20425b);
    }
}
