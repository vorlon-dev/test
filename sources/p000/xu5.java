package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xu5 extends aa5 {
    private static final xu5 zzk;
    private static volatile qb5 zzl;
    private int zzb;
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        xu5 xu5Var = new xu5();
        zzk = xu5Var;
        aa5.m272o(xu5.class, xu5Var);
    }

    /* JADX INFO: renamed from: E */
    public static wu5 m11394E() {
        return (wu5) zzk.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m11395A() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final float m11396B() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m11397C() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final double m11398D() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m11399F(long j) {
        this.zzb |= 1;
        this.zze = j;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m11400G(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m11401H(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m11402I() {
        this.zzb &= -5;
        this.zzg = zzk.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m11403J(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m11404K() {
        this.zzb &= -9;
        this.zzh = 0L;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m11405L(double d) {
        this.zzb |= 32;
        this.zzj = d;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m11406M() {
        this.zzb &= -33;
        this.zzj = 0.0d;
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
            return new wb5(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new xu5();
        }
        if (i2 == 4) {
            return new wu5(zzk);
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
        synchronized (xu5.class) {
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
    public final boolean m11407t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final long m11408u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final String m11409v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m11410w() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final String m11411x() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m11412y() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final long m11413z() {
        return this.zzh;
    }
}
