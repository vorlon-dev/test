package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vi0 {

    /* JADX INFO: renamed from: a */
    public static final rk0 f17710a;

    static {
        String property;
        pf1 pf1Var;
        rk0 rk0Var;
        int i = rb4.f14688a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            kj0 kj0Var = in0.f7320a;
            pf1Var = mf2.f10544a;
            pf1 pf1Var2 = pf1Var.f13406d;
            if (pf1Var == null) {
                rk0Var = pf1Var;
                rk0Var = ui0.f17033x;
            }
        } else {
            rk0Var = ui0.f17033x;
        }
        rk0Var = pf1Var;
        f17710a = rk0Var;
    }
}
