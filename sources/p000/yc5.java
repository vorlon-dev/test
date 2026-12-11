package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yc5 {

    /* JADX INFO: renamed from: a */
    public static final h26 f19583a;

    /* JADX INFO: renamed from: b */
    public static volatile String f19584b;

    /* JADX INFO: renamed from: c */
    public static final f55 f19585c;

    static {
        wc5 wc5Var = wc5.f18227b;
        int i = xr1.f19133c;
        z26 z26Var = new z26(wc5Var, true, bn3.f1643y);
        a70 a70Var = new a70();
        a70Var.f137a = z26Var;
        f19585c = new f55(a70Var, 14);
        f19583a = new h26("__phenotype_server_token", a70Var, "");
        f19584b = null;
    }

    /* JADX INFO: renamed from: a */
    public static String m11588a() {
        return (String) f19583a.get();
    }
}
