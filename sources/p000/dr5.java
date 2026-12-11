package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dr5 extends aa5 {
    private static final dr5 zzj;
    private static volatile qb5 zzk;
    private int zzb;
    private ma5 zze;
    private ma5 zzf;
    private ma5 zzg;
    private boolean zzh;
    private ma5 zzi;

    static {
        dr5 dr5Var = new dr5();
        zzj = dr5Var;
        aa5.m272o(dr5.class, dr5Var);
    }

    public dr5() {
        ub5 ub5Var = ub5.f16878e;
        this.zze = ub5Var;
        this.zzf = ub5Var;
        this.zzg = ub5Var;
        this.zzi = ub5Var;
    }

    /* JADX INFO: renamed from: z */
    public static dr5 m3175z() {
        return zzj;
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
            return new wb5(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zze", pq5.class, "zzf", rq5.class, "zzg", br5.class, "zzh", "zzi", pq5.class});
        }
        if (i2 == 3) {
            return new dr5();
        }
        if (i2 == 4) {
            return new hq5(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzk;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (dr5.class) {
            try {
                y95Var = zzk;
                if (y95Var == null) {
                    y95Var = new y95(zzj);
                    zzk = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final List m3176t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final List m3177u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final List m3178v() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m3179w() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3180x() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: y */
    public final ma5 m3181y() {
        return this.zzi;
    }
}
