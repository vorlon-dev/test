package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dq5 extends aa5 {
    private static final dq5 zzm;
    private static volatile qb5 zzn;
    private int zzb;
    private int zze;
    private String zzf = "";
    private ma5 zzg = ub5.f16878e;
    private boolean zzh;
    private jq5 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        dq5 dq5Var = new dq5();
        zzm = dq5Var;
        aa5.m272o(dq5.class, dq5Var);
    }

    /* JADX INFO: renamed from: F */
    public static bq5 m3155F() {
        return (bq5) zzm.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final jq5 m3156A() {
        jq5 jq5Var = this.zzi;
        return jq5Var == null ? jq5.m6562C() : jq5Var;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m3157B() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m3158C() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m3159D() {
        return (this.zzb & 64) != 0;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m3160E() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m3161G(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: H */
    public final void m3162H(int i, fq5 fq5Var) {
        ma5 ma5Var = this.zzg;
        if (!((p85) ma5Var).f13257a) {
            this.zzg = vc4.m10667t(ma5Var);
        }
        this.zzg.set(i, fq5Var);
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
            return new wb5(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", fq5.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new dq5();
        }
        if (i2 == 4) {
            return new bq5(zzm);
        }
        if (i2 == 5) {
            return zzm;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzn;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (dq5.class) {
            try {
                y95Var = zzn;
                if (y95Var == null) {
                    y95Var = new y95(zzm);
                    zzn = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3163t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m3164u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final String m3165v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final List m3166w() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: x */
    public final int m3167x() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: y */
    public final fq5 m3168y(int i) {
        return (fq5) this.zzg.get(i);
    }

    /* JADX INFO: renamed from: z */
    public final boolean m3169z() {
        return (this.zzb & 8) != 0;
    }
}
