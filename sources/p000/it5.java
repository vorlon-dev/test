package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class it5 extends aa5 {
    private static final it5 zze;
    private static volatile qb5 zzf;
    private ma5 zzb = ub5.f16878e;

    static {
        it5 it5Var = new it5();
        zze = it5Var;
        aa5.m272o(it5.class, it5Var);
    }

    /* JADX INFO: renamed from: u */
    public static at5 m5746u() {
        return (at5) zze.m281j();
    }

    /* JADX INFO: renamed from: v */
    public static it5 m5747v() {
        return zze;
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
            return new wb5(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", ft5.class});
        }
        if (i2 == 3) {
            return new it5();
        }
        if (i2 == 4) {
            return new at5(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzf;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (it5.class) {
            try {
                y95Var = zzf;
                if (y95Var == null) {
                    y95Var = new y95(zze);
                    zzf = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final List m5748t() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: w */
    public final void m5749w(ArrayList arrayList) {
        ma5 ma5Var = this.zzb;
        if (!((p85) ma5Var).f13257a) {
            this.zzb = vc4.m10667t(ma5Var);
        }
        o85.m8007d(arrayList, this.zzb);
    }
}
