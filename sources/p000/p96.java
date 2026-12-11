package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p96 extends mh5 {
    private static final p96 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;

    static {
        p96 p96Var = new p96();
        zzc = p96Var;
        mh5.m7487l(p96.class, p96Var);
    }

    /* JADX INFO: renamed from: u */
    public static p96 m8804u(xg5 xg5Var, hh5 hh5Var) {
        return (p96) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static o96 m8806x() {
        return (o96) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (n96.f11049a[i - 1]) {
            case 1:
                return new p96();
            case 2:
                return new o96(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzf", "zze"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (p96.class) {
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
    public final int m8807t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: w */
    public final int m8808w() {
        return this.zzf;
    }
}
