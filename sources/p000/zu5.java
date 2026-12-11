package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zu5 extends aa5 {
    private static final zu5 zze;
    private static volatile qb5 zzf;
    private ma5 zzb = ub5.f16878e;

    static {
        zu5 zu5Var = new zu5();
        zze = zu5Var;
        aa5.m272o(zu5.class, zu5Var);
    }

    /* JADX INFO: renamed from: v */
    public static zu5 m12083v() {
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
            return new wb5(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", av5.class});
        }
        if (i2 == 3) {
            return new zu5();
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
        synchronized (zu5.class) {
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
    public final List m12084t() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: u */
    public final int m12085u() {
        return this.zzb.size();
    }
}
