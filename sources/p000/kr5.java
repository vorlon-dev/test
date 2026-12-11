package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kr5 extends aa5 {
    private static final kr5 zzi;
    private static volatile qb5 zzj;
    private int zzb;
    private String zze = "";
    private boolean zzf;
    private boolean zzg;
    private int zzh;

    static {
        kr5 kr5Var = new kr5();
        zzi = kr5Var;
        aa5.m272o(kr5.class, kr5Var);
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m6908A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    @Override // p000.aa5
    /* JADX INFO: renamed from: s */
    public final Object mo285s(int i) {
        qb5 y95Var;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wb5(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new kr5();
        }
        if (i2 == 4) {
            return new ir5(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzj;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (kr5.class) {
            try {
                y95Var = zzj;
                if (y95Var == null) {
                    y95Var = new y95(zzi);
                    zzj = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final String m6909t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6910u() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m6911v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m6912w() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6913x() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m6914y() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final int m6915z() {
        return this.zzh;
    }
}
