package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ee3 {
    /* JADX INFO: renamed from: a */
    public static final ce3 m3373a(a43 a43Var) {
        Object objInvoke;
        String str;
        jx0.Companion.getClass();
        t54.f15872a.getClass();
        w54 w54Var = t54.f15873b;
        s54 s54Var = new s54(a43Var);
        w54Var.getClass();
        wb3 wb3Var = w54Var.f18068a;
        v54 v54Var = new v54(w54Var, s54Var);
        synchronized (wb3Var) {
            objInvoke = v54Var.invoke();
        }
        r54 r54Var = (r54) objInvoke;
        uw0 uw0Var = uw0.SDK_DISPATCHER_BOOTSTRAP;
        x54 x54Var = r54Var.f14593a;
        uw0Var.getClass();
        boolean z = uw0Var.m10516a() == tw0.APP_STARTUP && r54Var.f14594b.contains(uw0Var.m10517c());
        int i = de3.f3613a[x54Var.ordinal()];
        if (i == 1) {
            str = z ? "on" : "off, flag not in cache";
        } else if (i == 2) {
            str = "off, no cache yet";
        } else if (i == 3) {
            str = "off, cache unreadable";
        } else {
            if (i != 4) {
                C0522cg.m1945e();
                return null;
            }
            str = "off, no application";
        }
        return new ce3(z ? new C1326dq() : new y52(), str, x54Var == x54.NO_STORE || x54Var == x54.UNREADABLE, null, 8, null);
    }
}
