package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h23 extends AbstractC2724r {

    /* JADX INFO: renamed from: p */
    public static final C2714qs f6301p = new C2714qs();

    /* JADX INFO: renamed from: h */
    public final sl2 f6302h;

    /* JADX INFO: renamed from: i */
    public final String f6303i;

    /* JADX INFO: renamed from: j */
    public final h64 f6304j;

    /* JADX INFO: renamed from: k */
    public final String f6305k;

    /* JADX INFO: renamed from: l */
    public final g23 f6306l;

    /* JADX INFO: renamed from: m */
    public final gr3 f6307m;

    /* JADX INFO: renamed from: n */
    public final C3045yf f6308n;

    /* JADX INFO: renamed from: o */
    public boolean f6309o;

    public h23(sl2 sl2Var, fl2 fl2Var, tt0 tt0Var, k23 k23Var, u96 u96Var, Object obj, int i, int i2, String str, String str2, h64 h64Var, wx4 wx4Var, C0447av c0447av) {
        super(new jg1(23), h64Var, wx4Var, fl2Var, c0447av, false);
        this.f6307m = new gr3(this, 18);
        this.f6309o = false;
        this.f6304j = h64Var;
        this.f6302h = sl2Var;
        this.f6305k = str;
        this.f6303i = str2;
        this.f6308n = k23Var.f8910u;
        String str3 = sl2Var.f15523b;
        this.f6306l = new g23(this, i, h64Var, obj, tt0Var, u96Var, k23Var, i2);
    }

    @Override // p000.j00
    public final C3045yf getAttributes() {
        return this.f6308n;
    }
}
