package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mt5 extends aa5 {
    private static final mt5 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private int zze;
    private long zzf;

    static {
        mt5 mt5Var = new mt5();
        zzg = mt5Var;
        aa5.m272o(mt5.class, mt5Var);
    }

    /* JADX INFO: renamed from: x */
    public static jt5 m7561x() {
        return (jt5) zzg.m281j();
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new mt5();
        }
        if (i2 == 4) {
            return new jt5(zzg);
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
        synchronized (mt5.class) {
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
    public final boolean m7562t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m7563u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7564v() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: w */
    public final long m7565w() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m7566y(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m7567z(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }
}
