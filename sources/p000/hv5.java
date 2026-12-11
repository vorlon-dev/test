package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hv5 extends aa5 {
    private static final hv5 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private ma5 zze = ub5.f16878e;
    private zu5 zzf;

    static {
        hv5 hv5Var = new hv5();
        zzg = hv5Var;
        aa5.m272o(hv5.class, hv5Var);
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zze", kv5.class, "zzf"});
        }
        if (i2 == 3) {
            return new hv5();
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
        synchronized (hv5.class) {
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
    public final List m4729t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final zu5 m4730u() {
        zu5 zu5Var = this.zzf;
        return zu5Var == null ? zu5.m12083v() : zu5Var;
    }
}
