package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class sf4 extends ag4 {

    /* JADX INFO: renamed from: e */
    public static final String f15421e = String.valueOf((char) 0);

    /* JADX INFO: renamed from: d */
    public final bm0 f15422d;

    public sf4(sf4 sf4Var) {
        super(5);
        bm0 bm0Var = new bm0(17, false);
        this.f15422d = bm0Var;
        this.f300b = sf4Var.f300b;
        this.f301c = sf4Var.f301c;
        String strM1568x = sf4Var.f15422d.m1568x();
        bm0Var.m1565u();
        bm0Var.f1636b = strM1568x;
    }

    @Override // p000.ag4
    /* JADX INFO: renamed from: f */
    public final void mo367f() {
        this.f300b = -1;
        this.f301c = -1;
        this.f15422d.m1565u();
    }

    public String toString() {
        return this.f15422d.m1568x();
    }

    public sf4() {
        super(5);
        this.f15422d = new bm0(17, false);
    }
}
