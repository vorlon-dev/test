package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nz5 extends aa5 {
    private static final nz5 zzh;
    private static volatile qb5 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = "";

    static {
        nz5 nz5Var = new nz5();
        zzh = nz5Var;
        aa5.m272o(nz5.class, nz5Var);
    }

    /* JADX INFO: renamed from: A */
    public static nz5 m7921A() {
        return zzh;
    }

    /* JADX INFO: renamed from: z */
    public static kz5 m7922z() {
        return (kz5) zzh.m281j();
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m7923B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m7924C(long j) {
        this.zze = 1;
        this.zzf = Long.valueOf(j);
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m7925D(boolean z) {
        this.zze = 2;
        this.zzf = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m7926E(double d) {
        this.zze = 3;
        this.zzf = Double.valueOf(d);
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m7927F(String str) {
        str.getClass();
        this.zze = 4;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m7928G(u85 u85Var) {
        u85Var.getClass();
        this.zze = 5;
        this.zzf = u85Var;
    }

    /* JADX INFO: renamed from: H */
    public final int m7929H() {
        int i = this.zze;
        if (i == 0) {
            return 6;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i2;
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
            return new wb5(zzh, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i2 == 3) {
            return new nz5();
        }
        if (i2 == 4) {
            return new kz5(zzh);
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
        synchronized (nz5.class) {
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
    public final String m7930t() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: u */
    public final long m7931u() {
        if (this.zze == 1) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7932v() {
        if (this.zze == 2) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final double m7933w() {
        if (this.zze == 3) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public final String m7934x() {
        return this.zze == 4 ? (String) this.zzf : "";
    }

    /* JADX INFO: renamed from: y */
    public final v85 m7935y() {
        return this.zze == 5 ? (v85) this.zzf : v85.f17534b;
    }
}
