package p000;

import io.ktor.http.ContentDisposition;

/* JADX INFO: renamed from: yh */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3047yh implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C3047yh f19668a = new C3047yh();

    /* JADX INFO: renamed from: b */
    public static final dy0 f19669b = dy0.m3237a("baseAddress");

    /* JADX INFO: renamed from: c */
    public static final dy0 f19670c = dy0.m3237a(ContentDisposition.Parameters.Size);

    /* JADX INFO: renamed from: d */
    public static final dy0 f19671d = dy0.m3237a("name");

    /* JADX INFO: renamed from: e */
    public static final dy0 f19672e = dy0.m3237a("uuid");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        gc0 gc0Var = (gc0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7616g(f19669b, ((C1533hk) gc0Var).f6650a);
        C1533hk c1533hk = (C1533hk) gc0Var;
        n13Var.mo7616g(f19670c, c1533hk.f6651b);
        n13Var.mo7612a(f19671d, c1533hk.f6652c);
        String str = c1533hk.f6653d;
        n13Var.mo7612a(f19672e, str != null ? str.getBytes(xc0.f18886a) : null);
    }
}
