package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xp5 extends aa5 {
    private static final xp5 zzi;
    private static volatile qb5 zzj;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private String zze = "";
    private String zzg = "";

    static {
        xp5 xp5Var = new xp5();
        zzi = xp5Var;
        aa5.m272o(xp5.class, xp5Var);
    }

    /* JADX INFO: renamed from: t */
    public static vp5 m11362t() {
        return (vp5) zzi.m281j();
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
            return new wb5(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xp5();
        }
        if (i2 == 4) {
            return new vp5(zzi);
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
        synchronized (xp5.class) {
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

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m11363u(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m11364v() {
        this.zzb |= 2;
        this.zzf = true;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m11365w(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m11366x(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }
}
