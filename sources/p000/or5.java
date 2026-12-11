package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class or5 extends aa5 {
    private static final or5 zzw;
    private static volatile qb5 zzx;
    private int zzb;
    private long zze;
    private String zzf = "";
    private int zzg;
    private ma5 zzh;
    private ma5 zzi;
    private ma5 zzj;
    private String zzk;
    private boolean zzl;
    private ma5 zzm;
    private ma5 zzn;
    private String zzo;
    private String zzp;
    private dr5 zzq;
    private vr5 zzr;
    private ds5 zzs;
    private xr5 zzt;
    private rr5 zzu;
    private ha5 zzv;

    static {
        or5 or5Var = new or5();
        zzw = or5Var;
        aa5.m272o(or5.class, or5Var);
    }

    public or5() {
        ub5 ub5Var = ub5.f16878e;
        this.zzh = ub5Var;
        this.zzi = ub5Var;
        this.zzj = ub5Var;
        this.zzk = "";
        this.zzm = ub5Var;
        this.zzn = ub5Var;
        this.zzo = "";
        this.zzp = "";
        this.zzv = ca5.f2146e;
    }

    /* JADX INFO: renamed from: K */
    public static mr5 m8626K() {
        return (mr5) zzw.m281j();
    }

    /* JADX INFO: renamed from: L */
    public static or5 m8627L() {
        return zzw;
    }

    /* JADX INFO: renamed from: A */
    public final List m8628A() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: B */
    public final ma5 m8629B() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: C */
    public final int m8630C() {
        return this.zzm.size();
    }

    /* JADX INFO: renamed from: D */
    public final ma5 m8631D() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: E */
    public final String m8632E() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m8633F() {
        return (this.zzb & 128) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final dr5 m8634G() {
        dr5 dr5Var = this.zzq;
        return dr5Var == null ? dr5.m3175z() : dr5Var;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m8635H() {
        return (this.zzb & 512) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final ds5 m8636I() {
        ds5 ds5Var = this.zzs;
        return ds5Var == null ? ds5.m3185v() : ds5Var;
    }

    /* JADX INFO: renamed from: J */
    public final ha5 m8637J() {
        return this.zzv;
    }

    /* JADX INFO: renamed from: M */
    public final void m8638M(int i, kr5 kr5Var) {
        ma5 ma5Var = this.zzi;
        if (!((p85) ma5Var).f13257a) {
            this.zzi = vc4.m10667t(ma5Var);
        }
        this.zzi.set(i, kr5Var);
    }

    /* JADX INFO: renamed from: N */
    public final void m8639N() {
        this.zzj = ub5.f16878e;
    }

    /* JADX INFO: renamed from: O */
    public final void m8640O() {
        this.zzm = ub5.f16878e;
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
            return new wb5(zzw, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", as5.class, "zzi", kr5.class, "zzj", zp5.class, "zzk", "zzl", "zzm", hv5.class, "zzn", gr5.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
        }
        if (i2 == 3) {
            return new or5();
        }
        if (i2 == 4) {
            return new mr5(zzw);
        }
        if (i2 == 5) {
            return zzw;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzx;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (or5.class) {
            try {
                y95Var = zzx;
                if (y95Var == null) {
                    y95Var = new y95(zzw);
                    zzx = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m8641t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final long m8642u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m8643v() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: w */
    public final String m8644w() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final ma5 m8645x() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: y */
    public final int m8646y() {
        return this.zzi.size();
    }

    /* JADX INFO: renamed from: z */
    public final kr5 m8647z(int i) {
        return (kr5) this.zzi.get(i);
    }
}
