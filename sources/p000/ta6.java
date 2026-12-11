package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ta6 extends mh5 {
    private static final ta6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private gb6 zzf;
    private ia6 zzg;
    private int zzh;

    static {
        ta6 ta6Var = new ta6();
        zzc = ta6Var;
        mh5.m7487l(ta6.class, ta6Var);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m9997u(ta6 ta6Var, ia6 ia6Var) {
        ta6Var.zzg = ia6Var;
        ta6Var.zze |= 2;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m9999w(ta6 ta6Var, gb6 gb6Var) {
        ta6Var.zzf = gb6Var;
        ta6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: y */
    public static ra6 m10000y() {
        return (ra6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: z */
    public static ta6 m10001z() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final gb6 m10002A() {
        gb6 gb6Var = this.zzf;
        return gb6Var == null ? gb6.m4122x() : gb6Var;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ua6.f16864a[i - 1]) {
            case 1:
                return new ta6();
            case 2:
                return new ra6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (ta6.class) {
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
    public final ka6 m10003t() {
        ka6 ka6Var;
        int i = this.zzh;
        if (i == 0) {
            ka6Var = ka6.UNKNOWN_FORMAT;
        } else if (i == 1) {
            ka6Var = ka6.UNCOMPRESSED;
        } else if (i != 2) {
            ka6Var = i != 3 ? null : ka6.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        } else {
            ka6Var = ka6.COMPRESSED;
        }
        return ka6Var == null ? ka6.UNRECOGNIZED : ka6Var;
    }

    /* JADX INFO: renamed from: x */
    public final ia6 m10004x() {
        ia6 ia6Var = this.zzg;
        return ia6Var == null ? ia6.m4890v() : ia6Var;
    }
}
