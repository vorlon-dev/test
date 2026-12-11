package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g86 extends mh5 {
    private static final g86 zzc;
    private static volatile di5 zzd;
    private int zze;
    private n86 zzf;
    private bc6 zzg;

    static {
        g86 g86Var = new g86();
        zzc = g86Var;
        mh5.m7487l(g86.class, g86Var);
    }

    /* JADX INFO: renamed from: t */
    public static f86 m4072t() {
        return (f86) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static g86 m4073u(xg5 xg5Var, hh5 hh5Var) {
        return (g86) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m4074v(g86 g86Var, n86 n86Var) {
        g86Var.zzf = n86Var;
        g86Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m4075w(g86 g86Var, bc6 bc6Var) {
        g86Var.zzg = bc6Var;
        g86Var.zze |= 2;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (e86.f4152a[i - 1]) {
            case 1:
                return new g86();
            case 2:
                return new f86(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (g86.class) {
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

    /* JADX INFO: renamed from: x */
    public final n86 m4076x() {
        n86 n86Var = this.zzf;
        return n86Var == null ? n86.m7684x() : n86Var;
    }

    /* JADX INFO: renamed from: y */
    public final bc6 m4077y() {
        bc6 bc6Var = this.zzg;
        return bc6Var == null ? bc6.m1408z() : bc6Var;
    }
}
