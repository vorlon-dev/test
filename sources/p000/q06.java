package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q06 extends aa5 {
    private static final q06 zzf;
    private static volatile qb5 zzg;
    private int zzb;
    private boolean zze;

    static {
        q06 q06Var = new q06();
        zzf = q06Var;
        aa5.m272o(q06.class, q06Var);
    }

    /* JADX INFO: renamed from: u */
    public static q06 m9017u() {
        return zzf;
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
            return new wb5(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new q06();
        }
        if (i2 == 4) {
            return new hq5(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzg;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (q06.class) {
            try {
                y95Var = zzg;
                if (y95Var == null) {
                    y95Var = new y95(zzf);
                    zzg = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m9018t() {
        return this.zze;
    }
}
