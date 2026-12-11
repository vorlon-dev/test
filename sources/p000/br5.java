package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class br5 extends aa5 {
    private static final br5 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        br5 br5Var = new br5();
        zzg = br5Var;
        aa5.m272o(br5.class, br5Var);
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new br5();
        }
        if (i2 == 4) {
            return new hq5(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzh;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (br5.class) {
            try {
                y95Var = zzh;
                if (y95Var == null) {
                    y95Var = new y95(zzg);
                    zzh = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final String m1623t() {
        return this.zze;
    }
}
