package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rq5 extends aa5 {
    private static final rq5 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        rq5 rq5Var = new rq5();
        zzg = rq5Var;
        aa5.m272o(rq5.class, rq5Var);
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
            j85 j85Var = j85.f8265f;
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", j85Var, "zzf", j85Var});
        }
        if (i2 == 3) {
            return new rq5();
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
        synchronized (rq5.class) {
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
    public final int m9630t() {
        int iM9962F = t93.m9962F(this.zze);
        if (iM9962F == 0) {
            return 1;
        }
        return iM9962F;
    }

    /* JADX INFO: renamed from: u */
    public final int m9631u() {
        int iM9962F = t93.m9962F(this.zzf);
        if (iM9962F == 0) {
            return 1;
        }
        return iM9962F;
    }
}
