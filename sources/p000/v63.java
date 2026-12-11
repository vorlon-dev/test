package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v63 implements uh3, mk0 {

    /* JADX INFO: renamed from: c */
    public static final xh2 f17495c = new xh2(26);

    /* JADX INFO: renamed from: d */
    public static final i50 f17496d = new i50(5);

    /* JADX INFO: renamed from: a */
    public kk0 f17497a;

    /* JADX INFO: renamed from: b */
    public volatile uh3 f17498b;

    public v63(xh2 xh2Var, uh3 uh3Var) {
        this.f17497a = xh2Var;
        this.f17498b = uh3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10588a(kk0 kk0Var) {
        uh3 uh3Var;
        uh3 uh3Var2;
        uh3 uh3Var3 = this.f17498b;
        i50 i50Var = f17496d;
        if (uh3Var3 != i50Var) {
            kk0Var.mo209b(uh3Var3);
            return;
        }
        synchronized (this) {
            uh3Var = this.f17498b;
            if (uh3Var != i50Var) {
                uh3Var2 = uh3Var;
            } else {
                this.f17497a = new C2511m7(27, this.f17497a, kk0Var);
                uh3Var2 = null;
            }
        }
        if (uh3Var2 != null) {
            kk0Var.mo209b(uh3Var);
        }
    }

    @Override // p000.uh3
    public final Object get() {
        return this.f17498b.get();
    }
}
