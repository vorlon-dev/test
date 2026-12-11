package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vs5 extends aa5 {
    private static final vs5 zzl;
    private static volatile qb5 zzm;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        vs5 vs5Var = new vs5();
        zzl = vs5Var;
        aa5.m272o(vs5.class, vs5Var);
    }

    /* JADX INFO: renamed from: A */
    public static us5 m10719A() {
        return (us5) zzl.m281j();
    }

    /* JADX INFO: renamed from: B */
    public static vs5 m10720B() {
        return zzl;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m10721C(boolean z) {
        this.zzb |= 1;
        this.zze = z;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m10722D(boolean z) {
        this.zzb |= 2;
        this.zzf = z;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m10723E(boolean z) {
        this.zzb |= 4;
        this.zzg = z;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m10724F(boolean z) {
        this.zzb |= 8;
        this.zzh = z;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m10725G(boolean z) {
        this.zzb |= 16;
        this.zzi = z;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m10726H(boolean z) {
        this.zzb |= 32;
        this.zzj = z;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m10727I(boolean z) {
        this.zzb |= 64;
        this.zzk = z;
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
            return new wb5(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new vs5();
        }
        if (i2 == 4) {
            return new us5(zzl);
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
        synchronized (vs5.class) {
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
    public final boolean m10728t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m10729u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m10730v() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m10731w() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m10732x() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m10733y() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m10734z() {
        return this.zzk;
    }
}
