package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kv5 extends aa5 {
    private static final kv5 zzk;
    private static volatile qb5 zzl;
    private int zzb;
    private int zze;
    private ma5 zzf = ub5.f16878e;
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        kv5 kv5Var = new kv5();
        zzk = kv5Var;
        aa5.m272o(kv5.class, kv5Var);
    }

    /* JADX INFO: renamed from: A */
    public final double m6929A() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: B */
    public final int m6930B() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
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
            return new wb5(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zze", j85.f8275p, "zzf", kv5.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new kv5();
        }
        if (i2 == 4) {
            return new hq5(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzl;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (kv5.class) {
            try {
                y95Var = zzl;
                if (y95Var == null) {
                    y95Var = new y95(zzk);
                    zzl = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final List m6931t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: u */
    public final String m6932u() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m6933v() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: w */
    public final String m6934w() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6935x() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m6936y() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m6937z() {
        return (this.zzb & 16) != 0;
    }
}
