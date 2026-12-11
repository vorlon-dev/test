package p000;

import io.ktor.http.ContentDisposition;

/* JADX INFO: renamed from: qh */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2703qh implements m13 {

    /* JADX INFO: renamed from: a */
    public static final C2703qh f14150a = new C2703qh();

    /* JADX INFO: renamed from: b */
    public static final dy0 f14151b = dy0.m3237a(ContentDisposition.Parameters.FileName);

    /* JADX INFO: renamed from: c */
    public static final dy0 f14152c = dy0.m3237a("contents");

    @Override // p000.ur0
    /* JADX INFO: renamed from: a */
    public final void mo368a(Object obj, Object obj2) {
        zb0 zb0Var = (zb0) obj;
        n13 n13Var = (n13) obj2;
        n13Var.mo7612a(f14151b, ((C2836tj) zb0Var).f16136a);
        n13Var.mo7612a(f14152c, ((C2836tj) zb0Var).f16137b);
    }
}
