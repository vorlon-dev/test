package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ji5 extends mh5 {
    private static final ji5 zzc;
    private static volatile di5 zzd;
    private long zze;
    private int zzf;

    static {
        ji5 ji5Var = new ji5();
        zzc = ji5Var;
        mh5.m7487l(ji5.class, ji5Var);
    }

    /* JADX INFO: renamed from: x */
    public static ii5 m6521x() {
        return (ii5) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ki5.f9260a[i - 1]) {
            case 1:
                return new ji5();
            case 2:
                return new ii5(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (ji5.class) {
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
    public final int m6522t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final long m6523w() {
        return this.zze;
    }
}
