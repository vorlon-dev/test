package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zs5 extends aa5 {
    private static final zs5 zzi;
    private static volatile qb5 zzj;
    private int zzb;
    private int zze;
    private ou5 zzf;
    private ou5 zzg;
    private boolean zzh;

    static {
        zs5 zs5Var = new zs5();
        zzi = zs5Var;
        aa5.m272o(zs5.class, zs5Var);
    }

    /* JADX INFO: renamed from: A */
    public static xs5 m12042A() {
        return (xs5) zzi.m281j();
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m12043B(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m12044C(ou5 ou5Var) {
        this.zzf = ou5Var;
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m12045D(ou5 ou5Var) {
        this.zzg = ou5Var;
        this.zzb |= 4;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m12046E(boolean z) {
        this.zzb |= 8;
        this.zzh = z;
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
            return new wb5(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zs5();
        }
        if (i2 == 4) {
            return new xs5(zzi);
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
        synchronized (zs5.class) {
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
    public final boolean m12047t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m12048u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final ou5 m12049v() {
        ou5 ou5Var = this.zzf;
        return ou5Var == null ? ou5.m8681C() : ou5Var;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m12050w() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final ou5 m12051x() {
        ou5 ou5Var = this.zzg;
        return ou5Var == null ? ou5.m8681C() : ou5Var;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m12052y() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m12053z() {
        return this.zzh;
    }
}
