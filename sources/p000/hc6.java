package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hc6 extends mh5 {
    private static final hc6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;

    static {
        hc6 hc6Var = new hc6();
        zzc = hc6Var;
        mh5.m7487l(hc6.class, hc6Var);
    }

    /* JADX INFO: renamed from: x */
    public static fc6 m4484x() {
        return (fc6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: y */
    public static hc6 m4485y() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (jc6.f8342a[i - 1]) {
            case 1:
                return new hc6();
            case 2:
                return new fc6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (hc6.class) {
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
    public final int m4486t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final wb6 m4487w() {
        wb6 wb6VarM10976a = wb6.m10976a(this.zze);
        return wb6VarM10976a == null ? wb6.UNRECOGNIZED : wb6VarM10976a;
    }
}
