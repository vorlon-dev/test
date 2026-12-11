package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yt5 extends aa5 {
    private static final yt5 zzh;
    private static volatile qb5 zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private ss5 zzg;

    static {
        yt5 yt5Var = new yt5();
        zzh = yt5Var;
        aa5.m272o(yt5.class, yt5Var);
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
            return new wb5(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new yt5();
        }
        if (i2 == 4) {
            return new hq5(zzh);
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
        synchronized (yt5.class) {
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
}
