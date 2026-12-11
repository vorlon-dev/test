package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nc4 {

    /* JADX INFO: renamed from: a */
    public sw0[] f11097a;

    /* JADX INFO: renamed from: b */
    public boolean f11098b;

    /* JADX INFO: renamed from: c */
    public int f11099c;

    /* JADX INFO: renamed from: d */
    public Object f11100d;

    /* JADX INFO: renamed from: b */
    public static nc4 m7717b() {
        nc4 nc4Var = new nc4();
        nc4Var.f11098b = true;
        nc4Var.f11099c = 0;
        return nc4Var;
    }

    /* JADX INFO: renamed from: a */
    public nc4 m7718a() {
        lh0.m7222e("execute parameter required", ((gn3) this.f11100d) != null);
        sw0[] sw0VarArr = this.f11097a;
        boolean z = this.f11098b;
        int i = this.f11099c;
        nc4 nc4Var = new nc4();
        nc4Var.f11100d = this;
        nc4Var.f11097a = sw0VarArr;
        boolean z2 = false;
        if (sw0VarArr != null && z) {
            z2 = true;
        }
        nc4Var.f11098b = z2;
        nc4Var.f11099c = i;
        return nc4Var;
    }
}
