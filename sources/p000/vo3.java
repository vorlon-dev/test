package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vo3 {
    /* JADX INFO: renamed from: a */
    public static final boolean m10699a(vo3 vo3Var, da3 da3Var) {
        vo3Var.getClass();
        C1545hu c1545huM4563p = da3Var.f3548a;
        int iM4562k = C1545hu.m4562k(c1545huM4563p, AbstractC0500c.f1914a);
        if (iM4562k == -1) {
            iM4562k = C1545hu.m4562k(da3Var.f3548a, AbstractC0500c.f1915b);
        }
        if (iM4562k != -1) {
            c1545huM4563p = C1545hu.m4563p(c1545huM4563p, iM4562k + 1, 0, 2);
        } else if (da3Var.m2947e() != null && c1545huM4563p.mo3213d() == 2) {
            c1545huM4563p = C1545hu.f6799d;
        }
        return !v74.m10598L0(c1545huM4563p.m4565s(), ".class", true);
    }
}
