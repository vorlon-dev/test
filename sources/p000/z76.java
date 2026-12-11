package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z76 extends mh5 {
    private static final z76 zzc;
    private static volatile di5 zzd;
    private int zze;

    static {
        z76 z76Var = new z76();
        zzc = z76Var;
        mh5.m7487l(z76.class, z76Var);
    }

    /* JADX INFO: renamed from: v */
    public static y76 m11897v() {
        return (y76) zzc.m7493o();
    }

    /* JADX INFO: renamed from: w */
    public static z76 m11898w() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (x76.f18786a[i - 1]) {
            case 1:
                return new z76();
            case 2:
                return new y76(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (z76.class) {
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
    public final int m11899t() {
        return this.zze;
    }
}
