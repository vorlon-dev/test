package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nf6 extends mh5 {
    private static final nf6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private sf6 zzg;

    static {
        nf6 nf6Var = new nf6();
        zzc = nf6Var;
        mh5.m7487l(nf6.class, nf6Var);
    }

    /* JADX INFO: renamed from: u */
    public static nf6 m7727u(xg5 xg5Var, hh5 hh5Var) {
        return (nf6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m7728v(nf6 nf6Var, sf6 sf6Var) {
        nf6Var.zzg = sf6Var;
        nf6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static lf6 m7729w() {
        return (lf6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (pf6.f13412a[i - 1]) {
            case 1:
                return new nf6();
            case 2:
                return new lf6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (nf6.class) {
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
    public final int m7730t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final sf6 m7731x() {
        sf6 sf6Var = this.zzg;
        return sf6Var == null ? sf6.m9834w() : sf6Var;
    }
}
