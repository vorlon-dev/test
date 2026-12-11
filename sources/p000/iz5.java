package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iz5 extends aa5 {
    private static final iz5 zzl;
    private static volatile qb5 zzm;
    private int zzb;
    private String zze = "";
    private v85 zzf = v85.f17534b;
    private String zzg = "";
    private ma5 zzh;
    private ma5 zzi;
    private boolean zzj;
    private long zzk;

    static {
        iz5 iz5Var = new iz5();
        zzl = iz5Var;
        aa5.m272o(iz5.class, iz5Var);
    }

    public iz5() {
        ub5 ub5Var = ub5.f16878e;
        this.zzh = ub5Var;
        this.zzi = ub5Var;
    }

    /* JADX INFO: renamed from: z */
    public static fz5 m5813z() {
        return (fz5) zzl.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m5814A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m5815B(u85 u85Var) {
        u85Var.getClass();
        this.zzb |= 2;
        this.zzf = u85Var;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m5816C(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: D */
    public final void m5817D(nz5 nz5Var) {
        ma5 ma5Var = this.zzh;
        if (!((p85) ma5Var).f13257a) {
            this.zzh = vc4.m10667t(ma5Var);
        }
        this.zzh.add(nz5Var);
    }

    /* JADX INFO: renamed from: E */
    public final void m5818E(String str) {
        str.getClass();
        ma5 ma5Var = this.zzi;
        if (!((p85) ma5Var).f13257a) {
            this.zzi = vc4.m10667t(ma5Var);
        }
        this.zzi.add(str);
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m5819F(boolean z) {
        this.zzb |= 8;
        this.zzj = z;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m5820G(long j) {
        this.zzb |= 16;
        this.zzk = j;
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
            return new wb5(zzl, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzg", "zze", "zzf", "zzh", nz5.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new iz5();
        }
        if (i2 == 4) {
            return new fz5(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzm;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (iz5.class) {
            try {
                y95Var = zzm;
                if (y95Var == null) {
                    y95Var = new y95(zzl);
                    zzm = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final String m5821t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m5822u() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: v */
    public final v85 m5823v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final String m5824w() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: x */
    public final ma5 m5825x() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: y */
    public final long m5826y() {
        return this.zzk;
    }
}
