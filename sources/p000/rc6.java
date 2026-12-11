package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rc6 extends mh5 {
    private static final rc6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private uc6 zzf;

    static {
        rc6 rc6Var = new rc6();
        zzc = rc6Var;
        mh5.m7487l(rc6.class, rc6Var);
    }

    /* JADX INFO: renamed from: t */
    public static rc6 m9498t(xg5 xg5Var, hh5 hh5Var) {
        return (rc6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m9499u(rc6 rc6Var, uc6 uc6Var) {
        rc6Var.zzf = uc6Var;
        rc6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static qc6 m9500v() {
        return (qc6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (pc6.f13337a[i - 1]) {
            case 1:
                return new rc6();
            case 2:
                return new qc6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (rc6.class) {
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

    /* JADX INFO: renamed from: w */
    public final uc6 m9501w() {
        uc6 uc6Var = this.zzf;
        return uc6Var == null ? uc6.m10360A() : uc6Var;
    }
}
