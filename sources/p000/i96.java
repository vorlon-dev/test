package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i96 extends mh5 {
    private static final i96 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;

    static {
        i96 i96Var = new i96();
        zzc = i96Var;
        mh5.m7487l(i96.class, i96Var);
    }

    /* JADX INFO: renamed from: u */
    public static i96 m4879u(xg5 xg5Var, hh5 hh5Var) {
        return (i96) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static h96 m4881x() {
        return (h96) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (g96.f5710a[i - 1]) {
            case 1:
                return new i96();
            case 2:
                return new h96(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (i96.class) {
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
    public final int m4882t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: w */
    public final int m4883w() {
        return this.zzf;
    }
}
