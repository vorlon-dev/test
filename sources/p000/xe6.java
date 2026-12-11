package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xe6 extends mh5 {
    private static final xe6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private bf6 zzg;

    static {
        xe6 xe6Var = new xe6();
        zzc = xe6Var;
        mh5.m7487l(xe6.class, xe6Var);
    }

    /* JADX INFO: renamed from: u */
    public static xe6 m11268u(xg5 xg5Var, hh5 hh5Var) {
        return (xe6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m11269v(xe6 xe6Var, bf6 bf6Var) {
        xe6Var.zzg = bf6Var;
        xe6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static ve6 m11270w() {
        return (ve6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: y */
    public static di5 m11271y() {
        return (di5) zzc.mo1410d(7);
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ue6.f16944a[i - 1]) {
            case 1:
                return new xe6();
            case 2:
                return new ve6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (xe6.class) {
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
    public final int m11272t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final bf6 m11273x() {
        bf6 bf6Var = this.zzg;
        return bf6Var == null ? bf6.m1449y() : bf6Var;
    }
}
