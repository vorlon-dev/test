package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xa6 extends mh5 {
    private static final xa6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private cb6 zzg;
    private xg5 zzh = xg5.f18961b;

    static {
        xa6 xa6Var = new xa6();
        zzc = xa6Var;
        mh5.m7487l(xa6.class, xa6Var);
    }

    /* JADX INFO: renamed from: B */
    public static di5 m11229B() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: u */
    public static xa6 m11230u(xg5 xg5Var, hh5 hh5Var) {
        return (xa6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m11232w(xa6 xa6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        xa6Var.zzh = xg5Var;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m11233x(xa6 xa6Var, cb6 cb6Var) {
        xa6Var.zzg = cb6Var;
        xa6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: y */
    public static va6 m11234y() {
        return (va6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: A */
    public final xg5 m11235A() {
        return this.zzh;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ab6.f191a[i - 1]) {
            case 1:
                return new xa6();
            case 2:
                return new va6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (xa6.class) {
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
    public final int m11236t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: z */
    public final cb6 m11237z() {
        cb6 cb6Var = this.zzg;
        return cb6Var == null ? cb6.m1910C() : cb6Var;
    }
}
