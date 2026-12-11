package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f16 extends aa5 {
    private static final f16 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private w06 zze;
    private y06 zzf;

    static {
        f16 f16Var = new f16();
        zzg = f16Var;
        aa5.m272o(f16.class, f16Var);
    }

    /* JADX INFO: renamed from: v */
    public static f16 m3511v(byte[] bArr, o95 o95Var) {
        return (f16) aa5.m270e(zzg, bArr, o95Var);
    }

    /* JADX INFO: renamed from: w */
    public static e16 m3512w() {
        return (e16) zzg.m281j();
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new f16();
        }
        if (i2 == 4) {
            return new e16(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzh;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (f16.class) {
            try {
                y95Var = zzh;
                if (y95Var == null) {
                    y95Var = new y95(zzg);
                    zzh = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final w06 m3513t() {
        w06 w06Var = this.zze;
        return w06Var == null ? w06.m10797H() : w06Var;
    }

    /* JADX INFO: renamed from: u */
    public final y06 m3514u() {
        y06 y06Var = this.zzf;
        return y06Var == null ? y06.m11455t() : y06Var;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m3515x(w06 w06Var) {
        this.zze = w06Var;
        this.zzb |= 1;
    }
}
