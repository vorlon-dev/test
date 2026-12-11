package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lq5 extends aa5 {
    private static final lq5 zzk;
    private static volatile qb5 zzl;
    private int zzb;
    private int zze;
    private String zzf = "";
    private fq5 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        lq5 lq5Var = new lq5();
        zzk = lq5Var;
        aa5.m272o(lq5.class, lq5Var);
    }

    /* JADX INFO: renamed from: B */
    public static kq5 m7284B() {
        return (kq5) zzk.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m7285A() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m7286C(String str) {
        this.zzb |= 2;
        this.zzf = str;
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
            return new wb5(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new lq5();
        }
        if (i2 == 4) {
            return new kq5(zzk);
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
        synchronized (lq5.class) {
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
    public final boolean m7287t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m7288u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final String m7289v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final fq5 m7290w() {
        fq5 fq5Var = this.zzg;
        return fq5Var == null ? fq5.m3842B() : fq5Var;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m7291x() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m7292y() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m7293z() {
        return (this.zzb & 32) != 0;
    }
}
