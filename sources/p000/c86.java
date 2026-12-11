package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c86 extends mh5 {
    private static final c86 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private j86 zzg;
    private vb6 zzh;

    static {
        c86 c86Var = new c86();
        zzc = c86Var;
        mh5.m7487l(c86.class, c86Var);
    }

    /* JADX INFO: renamed from: A */
    public static di5 m1868A() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: u */
    public static c86 m1869u(xg5 xg5Var, hh5 hh5Var) {
        return (c86) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m1870v(c86 c86Var, j86 j86Var) {
        c86Var.zzg = j86Var;
        c86Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m1871w(c86 c86Var, vb6 vb6Var) {
        c86Var.zzh = vb6Var;
        c86Var.zze |= 2;
    }

    /* JADX INFO: renamed from: x */
    public static b86 m1872x() {
        return (b86) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (a86.f154a[i - 1]) {
            case 1:
                return new c86();
            case 2:
                return new b86(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (c86.class) {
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
    public final int m1873t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final j86 m1874y() {
        j86 j86Var = this.zzg;
        return j86Var == null ? j86.m6361x() : j86Var;
    }

    /* JADX INFO: renamed from: z */
    public final vb6 m1875z() {
        vb6 vb6Var = this.zzh;
        return vb6Var == null ? vb6.m10641z() : vb6Var;
    }
}
