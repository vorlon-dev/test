package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n56 extends aa5 {
    private static final n56 zzj;
    private static volatile qb5 zzk;
    private int zzb;
    private long zzh;
    private String zze = "";
    private v85 zzf = v85.f17534b;
    private String zzg = "";
    private ma5 zzi = ub5.f16878e;

    static {
        n56 n56Var = new n56();
        zzj = n56Var;
        aa5.m272o(n56.class, n56Var);
    }

    /* JADX INFO: renamed from: A */
    public static n56 m7657A() {
        return zzj;
    }

    /* JADX INFO: renamed from: z */
    public static l56 m7658z() {
        return (l56) zzj.m281j();
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m7659B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m7660C(v85 v85Var) {
        v85Var.getClass();
        this.zzb |= 2;
        this.zzf = v85Var;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m7661D(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m7662E(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    /* JADX INFO: renamed from: F */
    public final void m7663F(p56 p56Var) {
        ma5 ma5Var = this.zzi;
        if (!((p85) ma5Var).f13257a) {
            this.zzi = vc4.m10667t(ma5Var);
        }
        this.zzi.add(p56Var);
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
            return new wb5(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", p56.class});
        }
        if (i2 == 3) {
            return new n56();
        }
        if (i2 == 4) {
            return new l56(zzj);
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
        synchronized (n56.class) {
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
    public final String m7664t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final v85 m7665u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final String m7666v() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: w */
    public final long m7667w() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: x */
    public final ma5 m7668x() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: y */
    public final int m7669y() {
        return this.zzi.size();
    }
}
