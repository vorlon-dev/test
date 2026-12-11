package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y06 extends aa5 {
    private static final y06 zzo;
    private static volatile qb5 zzp;
    private int zzb;
    private boolean zzf;
    private ma5 zzh;
    private ma5 zzi;
    private ha5 zzj;
    private b16 zzk;
    private boolean zzl;
    private boolean zzm;
    private q06 zzn;
    private v85 zze = v85.f17534b;
    private String zzg = "";

    static {
        y06 y06Var = new y06();
        zzo = y06Var;
        aa5.m272o(y06.class, y06Var);
    }

    public y06() {
        ub5 ub5Var = ub5.f16878e;
        this.zzh = ub5Var;
        this.zzi = ub5Var;
        this.zzj = ca5.f2146e;
    }

    /* JADX INFO: renamed from: t */
    public static y06 m11455t() {
        return zzo;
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
            return new wb5(zzo, "\u0004\n\u0000\u0001\u0001\f\n\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0007ࠬ\bဉ\u0003\nဇ\u0004\u000bဇ\u0005\fဉ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", j85.f8261b, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new y06();
        }
        if (i2 == 4) {
            return new hq5(zzo);
        }
        if (i2 == 5) {
            return zzo;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzp;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (y06.class) {
            try {
                y95Var = zzp;
                if (y95Var == null) {
                    y95Var = new y95(zzo);
                    zzp = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }
}
