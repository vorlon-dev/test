package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r13 {

    /* JADX INFO: renamed from: a */
    public static final r13 f14517a = new r13();

    private r13() {
    }

    /* JADX INFO: renamed from: a */
    public static q13 m9438a(p13 p13Var, p13 p13Var2) {
        gc2 gc2Var;
        gc2 gc2Var2 = p13Var2.f13066b;
        boolean z = false;
        if (p13Var != null && p13Var.f13065a) {
            z = true;
        }
        boolean z2 = p13Var2.f13065a;
        if (!z && z2) {
            if (gc2Var2 == null) {
                gc2Var2 = gc2.ERROR;
            }
            return new q13.C2683b(gc2Var2);
        }
        if (z && !z2) {
            return q13.C2682a.f13807a;
        }
        if (z && z2) {
            if ((p13Var != null ? p13Var.f13066b : null) != gc2Var2) {
                if (p13Var == null || (gc2Var = p13Var.f13066b) == null) {
                    gc2Var = gc2.ERROR;
                }
                if (gc2Var2 == null) {
                    gc2Var2 = gc2.ERROR;
                }
                return new q13.C2685d(gc2Var, gc2Var2);
            }
        }
        return q13.C2684c.f13809a;
    }
}
