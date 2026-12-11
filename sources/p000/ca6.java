package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ca6 extends mh5 {
    private static final ca6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private xg5 zzf = xg5.f18961b;

    static {
        ca6 ca6Var = new ca6();
        zzc = ca6Var;
        mh5.m7487l(ca6.class, ca6Var);
    }

    /* JADX INFO: renamed from: u */
    public static ca6 m1896u(xg5 xg5Var, hh5 hh5Var) {
        return (ca6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m1897v(ca6 ca6Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        ca6Var.zzf = ah5Var;
    }

    /* JADX INFO: renamed from: w */
    public static ba6 m1898w() {
        return (ba6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: y */
    public static di5 m1899y() {
        return (di5) zzc.mo1410d(7);
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (aa6.f178a[i - 1]) {
            case 1:
                return new ca6();
            case 2:
                return new ba6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (ca6.class) {
                    try {
                        lh5Var = zzd;
                        if (lh5Var == null) {
                            lh5Var = new lh5();
                            zzd = lh5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return lh5Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final int m1900t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: x */
    public final xg5 m1901x() {
        return this.zzf;
    }
}
