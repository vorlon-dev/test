package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e46 extends aa5 {
    private static final e46 zze;
    private static volatile qb5 zzf;
    private ma5 zzb = ub5.f16878e;

    static {
        e46 e46Var = new e46();
        zze = e46Var;
        aa5.m272o(e46.class, e46Var);
    }

    /* JADX INFO: renamed from: u */
    public static e46 m3304u(byte[] bArr, o95 o95Var) {
        return (e46) aa5.m270e(zze, bArr, o95Var);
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
            return new wb5(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new e46();
        }
        if (i2 == 4) {
            return new hq5(zze);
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
        synchronized (e46.class) {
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
    public final List m3305t() {
        return this.zzb;
    }
}
