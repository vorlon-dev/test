package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jq5 extends aa5 {
    private static final jq5 zzj;
    private static volatile qb5 zzk;
    private int zzb;
    private int zze;
    private boolean zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        jq5 jq5Var = new jq5();
        zzj = jq5Var;
        aa5.m272o(jq5.class, jq5Var);
    }

    /* JADX INFO: renamed from: C */
    public static jq5 m6562C() {
        return zzj;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m6563A() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final String m6564B() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: D */
    public final int m6565D() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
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
            return new wb5(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zze", j85.f8262c, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new jq5();
        }
        if (i2 == 4) {
            return new hq5(zzj);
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
        synchronized (jq5.class) {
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
    public final boolean m6566t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6567u() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m6568v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m6569w() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final String m6570x() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m6571y() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final String m6572z() {
        return this.zzh;
    }
}
