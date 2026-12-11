package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: lh */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2469lh implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C2469lh f9930a = new C2469lh();

    /* JADX INFO: renamed from: b */
    public static final dy0 f9931b = dy0.m3237a("arch");

    /* JADX INFO: renamed from: c */
    public static final dy0 f9932c = dy0.m3237a("libraryName");

    /* JADX INFO: renamed from: d */
    public static final dy0 f9933d = dy0.m3237a(Constants.BUILD_ID);

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        wb0 wb0Var = (wb0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f9931b, ((C2705qj) wb0Var).f14185a);
        C2705qj c2705qj = (C2705qj) wb0Var;
        n13Var.mo7612a(f9932c, c2705qj.f14186b);
        n13Var.mo7612a(f9933d, c2705qj.f14187c);
    }
}
