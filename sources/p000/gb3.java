package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gb3 {

    /* JADX INFO: renamed from: a */
    public final rl5 f5744a;

    /* JADX INFO: renamed from: c */
    public final db3 f5746c;

    /* JADX INFO: renamed from: d */
    public boolean f5747d = false;

    /* JADX INFO: renamed from: b */
    public x60 f5745b = x60.f18736d;

    public gb3(rl5 rl5Var, db3 db3Var) {
        this.f5744a = rl5Var;
        this.f5746c = db3Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m4113a(gb3 gb3Var, x60 x60Var) {
        gb3Var.f5745b = x60Var;
        if (x60Var == x60.f18734b || x60Var == x60.f18735c) {
            gb3Var.f5747d = true;
        } else if (x60Var == x60.f18736d) {
            gb3Var.f5747d = false;
        }
    }
}
