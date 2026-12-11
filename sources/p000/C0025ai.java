package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: renamed from: ai */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0025ai implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C0025ai f330a = new C0025ai();

    /* JADX INFO: renamed from: b */
    public static final dy0 f331b = dy0.m3237a("type");

    /* JADX INFO: renamed from: c */
    public static final dy0 f332c = dy0.m3237a(Constants.REASON);

    /* JADX INFO: renamed from: d */
    public static final dy0 f333d = dy0.m3237a("frames");

    /* JADX INFO: renamed from: e */
    public static final dy0 f334e = dy0.m3237a("causedBy");

    /* JADX INFO: renamed from: f */
    public static final dy0 f335f = dy0.m3237a("overflowCount");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        hc0 hc0Var = (hc0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f331b, ((C1573ik) hc0Var).f7267a);
        C1573ik c1573ik = (C1573ik) hc0Var;
        n13Var.mo7612a(f332c, c1573ik.f7268b);
        n13Var.mo7612a(f333d, c1573ik.f7269c);
        n13Var.mo7612a(f334e, c1573ik.f7270d);
        n13Var.mo7614e(f335f, c1573ik.f7271e);
    }
}
