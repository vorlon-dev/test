package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bc6 extends mh5 {
    private static final bc6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private hc6 zzf;
    private int zzg;
    private int zzh;

    static {
        bc6 bc6Var = new bc6();
        zzc = bc6Var;
        mh5.m7487l(bc6.class, bc6Var);
    }

    /* JADX INFO: renamed from: u */
    public static bc6 m1404u(xg5 xg5Var, hh5 hh5Var) {
        return (bc6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m1406w(bc6 bc6Var, hc6 hc6Var) {
        bc6Var.zzf = hc6Var;
        bc6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: y */
    public static zb6 m1407y() {
        return (zb6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: z */
    public static bc6 m1408z() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final hc6 m1409A() {
        hc6 hc6Var = this.zzf;
        return hc6Var == null ? hc6.m4485y() : hc6Var;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ec6.f4256a[i - 1]) {
            case 1:
                return new bc6();
            case 2:
                return new zb6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (bc6.class) {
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

    /* JADX INFO: renamed from: t */
    public final int m1411t() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: x */
    public final int m1412x() {
        return this.zzh;
    }
}
