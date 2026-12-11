package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c96 extends mh5 {
    private static final c96 zzc;
    private static volatile di5 zzd;
    private int zze;

    static {
        c96 c96Var = new c96();
        zzc = c96Var;
        mh5.m7487l(c96.class, c96Var);
    }

    /* JADX INFO: renamed from: v */
    public static b96 m1887v() {
        return (b96) zzc.m7493o();
    }

    /* JADX INFO: renamed from: w */
    public static c96 m1888w() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (a96.f173a[i - 1]) {
            case 1:
                return new c96();
            case 2:
                return new b96(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (c96.class) {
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
    public final int m1889t() {
        return this.zze;
    }
}
