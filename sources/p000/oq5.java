package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oq5 extends aa5 {
    private static final oq5 zzi;
    private static volatile qb5 zzj;
    private int zzb;
    private int zze;
    private boolean zzg;
    private String zzf = "";
    private ma5 zzh = ub5.f16878e;

    static {
        oq5 oq5Var = new oq5();
        zzi = oq5Var;
        aa5.m272o(oq5.class, oq5Var);
    }

    /* JADX INFO: renamed from: A */
    public static oq5 m8617A() {
        return zzi;
    }

    /* JADX INFO: renamed from: B */
    public final int m8618B() {
        int i;
        switch (this.zze) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 1;
        }
        return i;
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
            return new wb5(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zze", j85.f8263d, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new oq5();
        }
        if (i2 == 4) {
            return new hq5(zzi);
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
        synchronized (oq5.class) {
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
    public final boolean m8619t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m8620u() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: v */
    public final String m8621v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m8622w() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m8623x() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final ma5 m8624y() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: z */
    public final int m8625z() {
        return this.zzh.size();
    }
}
