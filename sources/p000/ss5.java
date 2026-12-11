package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ss5 extends aa5 {
    private static final ss5 zzl;
    private static volatile qb5 zzm;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        ss5 ss5Var = new ss5();
        zzl = ss5Var;
        aa5.m272o(ss5.class, ss5Var);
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
            return new wb5(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new ss5();
        }
        if (i2 == 4) {
            return new hq5(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzm;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (ss5.class) {
            try {
                y95Var = zzm;
                if (y95Var == null) {
                    y95Var = new y95(zzl);
                    zzm = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }
}
