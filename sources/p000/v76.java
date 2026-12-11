package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v76 extends mh5 {
    private static final v76 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private z76 zzg;

    static {
        v76 v76Var = new v76();
        zzc = v76Var;
        mh5.m7487l(v76.class, v76Var);
    }

    /* JADX INFO: renamed from: u */
    public static v76 m10608u(xg5 xg5Var, hh5 hh5Var) {
        return (v76) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m10610w(v76 v76Var, z76 z76Var) {
        v76Var.zzg = z76Var;
        v76Var.zze |= 1;
    }

    /* JADX INFO: renamed from: x */
    public static u76 m10611x() {
        return (u76) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (t76.f15933a[i - 1]) {
            case 1:
                return new v76();
            case 2:
                return new u76(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (v76.class) {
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
    public final int m10612t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final z76 m10613y() {
        z76 z76Var = this.zzg;
        return z76Var == null ? z76.m11898w() : z76Var;
    }
}
