package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fq5 extends aa5 {
    private static final fq5 zzi;
    private static volatile qb5 zzj;
    private int zzb;
    private oq5 zze;
    private jq5 zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        fq5 fq5Var = new fq5();
        zzi = fq5Var;
        aa5.m272o(fq5.class, fq5Var);
    }

    /* JADX INFO: renamed from: B */
    public static fq5 m3842B() {
        return zzi;
    }

    /* JADX INFO: renamed from: A */
    public final String m3843A() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m3844C(String str) {
        this.zzb |= 8;
        this.zzh = str;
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
            return new wb5(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new fq5();
        }
        if (i2 == 4) {
            return new eq5(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzj;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (fq5.class) {
            try {
                y95Var = zzj;
                if (y95Var == null) {
                    y95Var = new y95(zzi);
                    zzj = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3845t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final oq5 m3846u() {
        oq5 oq5Var = this.zze;
        return oq5Var == null ? oq5.m8617A() : oq5Var;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3847v() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: w */
    public final jq5 m3848w() {
        jq5 jq5Var = this.zzf;
        return jq5Var == null ? jq5.m6562C() : jq5Var;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3849x() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3850y() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m3851z() {
        return (this.zzb & 8) != 0;
    }
}
