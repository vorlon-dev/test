package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: pi */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2661pi implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C2661pi f13454a = new C2661pi();

    /* JADX INFO: renamed from: b */
    public static final dy0 f13455b = new dy0("eventsDroppedCount", ba0.m1383v(ba0.m1382u(mh3.class, new C2519mf(1))));

    /* JADX INFO: renamed from: c */
    public static final dy0 f13456c = new dy0(Constants.REASON, ba0.m1383v(ba0.m1382u(mh3.class, new C2519mf(3))));

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        xb2 xb2Var = (xb2) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7616g(f13455b, xb2Var.f18859a);
        n13Var.mo7612a(f13456c, xb2Var.f18860b);
    }
}
