package p000;

import android.os.Build;

/* JADX INFO: renamed from: zi */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3092zi implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C3092zi f20541a = new C3092zi();

    /* JADX INFO: renamed from: b */
    public static final dy0 f20542b = dy0.m3237a("packageName");

    /* JADX INFO: renamed from: c */
    public static final dy0 f20543c = dy0.m3237a("versionName");

    /* JADX INFO: renamed from: d */
    public static final dy0 f20544d = dy0.m3237a("appBuildVersion");

    /* JADX INFO: renamed from: e */
    public static final dy0 f20545e = dy0.m3237a("deviceManufacturer");

    /* JADX INFO: renamed from: f */
    public static final dy0 f20546f = dy0.m3237a("currentProcessDetails");

    /* JADX INFO: renamed from: g */
    public static final dy0 f20547g = dy0.m3237a("appProcessDetails");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        C2512m8 c2512m8 = (C2512m8) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f20542b, c2512m8.f10402a);
        n13Var.mo7612a(f20543c, c2512m8.f10403b);
        n13Var.mo7612a(f20544d, c2512m8.f10404c);
        n13Var.mo7612a(f20545e, Build.MANUFACTURER);
        n13Var.mo7612a(f20546f, c2512m8.f10405d);
        n13Var.mo7612a(f20547g, c2512m8.f10406e);
    }
}
