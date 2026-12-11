package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b16 extends aa5 {
    private static final b16 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private String zze = "";
    private long zzf;

    static {
        b16 b16Var = new b16();
        zzg = b16Var;
        aa5.m272o(b16.class, b16Var);
    }

    /* JADX INFO: renamed from: v */
    public static b16 m1310v() {
        return zzg;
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new b16();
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
        synchronized (b16.class) {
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
    public final String m1311t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final long m1312u() {
        return this.zzf;
    }
}
