package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rr5 extends aa5 {
    private static final rr5 zze;
    private static volatile qb5 zzf;
    private ma5 zzb = ub5.f16878e;

    static {
        rr5 rr5Var = new rr5();
        zze = rr5Var;
        aa5.m272o(rr5.class, rr5Var);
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
            return new wb5(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new rr5();
        }
        if (i2 == 4) {
            return new hq5(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzf;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (rr5.class) {
            try {
                y95Var = zzf;
                if (y95Var == null) {
                    y95Var = new y95(zze);
                    zzf = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }
}
