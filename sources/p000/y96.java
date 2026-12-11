package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y96 extends mh5 {
    private static final y96 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;

    static {
        y96 y96Var = new y96();
        zzc = y96Var;
        mh5.m7487l(y96.class, y96Var);
    }

    /* JADX INFO: renamed from: u */
    public static y96 m11542u(xg5 xg5Var, hh5 hh5Var) {
        return (y96) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static w96 m11544x() {
        return (w96) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (v96.f17554a[i - 1]) {
            case 1:
                return new y96();
            case 2:
                return new w96(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (y96.class) {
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
    public final int m11545t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: w */
    public final int m11546w() {
        return this.zzf;
    }
}
