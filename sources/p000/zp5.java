package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zp5 extends aa5 {
    private static final zp5 zzj;
    private static volatile qb5 zzk;
    private int zzb;
    private int zze;
    private ma5 zzf;
    private ma5 zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        zp5 zp5Var = new zp5();
        zzj = zp5Var;
        aa5.m272o(zp5.class, zp5Var);
    }

    public zp5() {
        ub5 ub5Var = ub5.f16878e;
        this.zzf = ub5Var;
        this.zzg = ub5Var;
    }

    /* JADX INFO: renamed from: A */
    public final dq5 m12017A(int i) {
        return (dq5) this.zzg.get(i);
    }

    /* JADX INFO: renamed from: B */
    public final void m12018B(int i, lq5 lq5Var) {
        ma5 ma5Var = this.zzf;
        if (!((p85) ma5Var).f13257a) {
            this.zzf = vc4.m10667t(ma5Var);
        }
        this.zzf.set(i, lq5Var);
    }

    /* JADX INFO: renamed from: C */
    public final void m12019C(int i, dq5 dq5Var) {
        ma5 ma5Var = this.zzg;
        if (!((p85) ma5Var).f13257a) {
            this.zzg = vc4.m10667t(ma5Var);
        }
        this.zzg.set(i, dq5Var);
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
            return new wb5(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zze", "zzf", lq5.class, "zzg", dq5.class, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zp5();
        }
        if (i2 == 4) {
            return new yp5(zzj);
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
        synchronized (zp5.class) {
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
    public final boolean m12020t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m12021u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final List m12022v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final int m12023w() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: x */
    public final lq5 m12024x(int i) {
        return (lq5) this.zzf.get(i);
    }

    /* JADX INFO: renamed from: y */
    public final ma5 m12025y() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final int m12026z() {
        return this.zzg.size();
    }
}
