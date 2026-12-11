package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f18203a;

    /* JADX INFO: renamed from: b */
    public final int f18204b;

    /* JADX INFO: renamed from: c */
    public final String f18205c;

    /* JADX INFO: renamed from: d */
    public final String f18206d;

    public wb4(int i, int i2, String str, String str2) {
        this.f18203a = i;
        this.f18204b = i2;
        this.f18205c = str;
        this.f18206d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wb4 wb4Var = (wb4) obj;
        wb4Var.getClass();
        int i = this.f18203a - wb4Var.f18203a;
        return i == 0 ? this.f18204b - wb4Var.f18204b : i;
    }
}
