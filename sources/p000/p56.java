package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p56 extends aa5 {
    private static final p56 zzh;
    private static volatile qb5 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = "";

    static {
        p56 p56Var = new p56();
        zzh = p56Var;
        aa5.m272o(p56.class, p56Var);
    }

    /* JADX INFO: renamed from: z */
    public static o56 m8740z() {
        return (o56) zzh.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m8741A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m8742B(long j) {
        this.zze = 2;
        this.zzf = Long.valueOf(j);
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m8743C(boolean z) {
        this.zze = 3;
        this.zzf = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m8744D(double d) {
        this.zze = 4;
        this.zzf = Double.valueOf(d);
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m8745E(String str) {
        str.getClass();
        this.zze = 5;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m8746F(v85 v85Var) {
        v85Var.getClass();
        this.zze = 6;
        this.zzf = v85Var;
    }

    /* JADX INFO: renamed from: G */
    public final int m8747G() {
        int i = this.zze;
        if (i == 0) {
            return 6;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i != 5) {
            return i != 6 ? 0 : 5;
        }
        return 4;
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
            return new wb5(zzh, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u00025\u0000\u0003:\u0000\u00043\u0000\u0005;\u0000\u0006=\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i2 == 3) {
            return new p56();
        }
        if (i2 == 4) {
            return new o56(zzh);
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
        synchronized (p56.class) {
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
    public final String m8748t() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: u */
    public final long m8749u() {
        if (this.zze == 2) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m8750v() {
        if (this.zze == 3) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final double m8751w() {
        if (this.zze == 4) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public final String m8752x() {
        return this.zze == 5 ? (String) this.zzf : "";
    }

    /* JADX INFO: renamed from: y */
    public final v85 m8753y() {
        return this.zze == 6 ? (v85) this.zzf : v85.f17534b;
    }
}
