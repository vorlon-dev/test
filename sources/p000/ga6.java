package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ga6 extends mh5 {
    private static final ga6 zzc;
    private static volatile di5 zzd;

    static {
        ga6 ga6Var = new ga6();
        zzc = ga6Var;
        mh5.m7487l(ga6.class, ga6Var);
    }

    /* JADX INFO: renamed from: t */
    public static void m4096t(xg5 xg5Var, hh5 hh5Var) {
    }

    /* JADX INFO: renamed from: u */
    public static ga6 m4097u() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (da6.f3555a[i - 1]) {
            case 1:
                return new ga6();
            case 2:
                return new ea6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0000", null);
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (ga6.class) {
                    try {
                        lh5Var = zzd;
                        if (lh5Var == null) {
                            lh5Var = new lh5();
                            zzd = lh5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return lh5Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }
}
