package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oa6 extends mh5 {
    private static final oa6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private ta6 zzf;

    static {
        oa6 oa6Var = new oa6();
        zzc = oa6Var;
        mh5.m7487l(oa6.class, oa6Var);
    }

    /* JADX INFO: renamed from: t */
    public static na6 m8019t() {
        return (na6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static oa6 m8020u(xg5 xg5Var, hh5 hh5Var) {
        return (oa6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m8021v(oa6 oa6Var, ta6 ta6Var) {
        oa6Var.zzf = ta6Var;
        oa6Var.zze |= 1;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (qa6.f14029a[i - 1]) {
            case 1:
                return new oa6();
            case 2:
                return new na6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (oa6.class) {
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
    public final ta6 m8022w() {
        ta6 ta6Var = this.zzf;
        return ta6Var == null ? ta6.m10001z() : ta6Var;
    }
}
