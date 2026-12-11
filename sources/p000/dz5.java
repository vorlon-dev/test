package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dz5 extends aa5 {
    private static final dz5 zzh;
    private static volatile qb5 zzi;
    private int zzb;
    private cz5 zzf;
    private String zze = "";
    private String zzg = "";

    static {
        dz5 dz5Var = new dz5();
        zzh = dz5Var;
        aa5.m272o(dz5.class, dz5Var);
    }

    /* JADX INFO: renamed from: u */
    public static yy5 m3252u() {
        return (yy5) zzh.m281j();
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
            return new wb5(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new dz5();
        }
        if (i2 == 4) {
            return new yy5(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzi;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (dz5.class) {
            try {
                y95Var = zzi;
                if (y95Var == null) {
                    y95Var = new y95(zzh);
                    zzi = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final String m3253t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m3254v(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m3255w(cz5 cz5Var) {
        this.zzf = cz5Var;
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m3256x(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }
}
