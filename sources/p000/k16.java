package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k16 extends aa5 {
    private static final k16 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private ma5 zze = ub5.f16878e;
    private String zzf = "";

    static {
        k16 k16Var = new k16();
        zzg = k16Var;
        aa5.m272o(k16.class, k16Var);
    }

    /* JADX INFO: renamed from: u */
    public static k16 m6654u() {
        return zzg;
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new k16();
        }
        if (i2 == 4) {
            return new i16(zzg);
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
        synchronized (k16.class) {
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
    public final List m6655t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final void m6656v(String str) {
        ma5 ma5Var = this.zze;
        if (!((p85) ma5Var).f13257a) {
            this.zze = vc4.m10667t(ma5Var);
        }
        this.zze.add("");
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m6657w(String str) {
        this.zzb |= 1;
        this.zzf = "";
    }
}
