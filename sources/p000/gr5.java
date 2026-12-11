package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gr5 extends aa5 {
    private static final gr5 zzh;
    private static volatile qb5 zzi;
    private int zzb;
    private String zze = "";
    private ma5 zzf = ub5.f16878e;
    private boolean zzg;

    static {
        gr5 gr5Var = new gr5();
        zzh = gr5Var;
        aa5.m272o(gr5.class, gr5Var);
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
            return new wb5(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zze", "zzf", xr5.class, "zzg"});
        }
        if (i2 == 3) {
            return new gr5();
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
        synchronized (gr5.class) {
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
    public final String m4298t() {
        return this.zze;
    }
}
