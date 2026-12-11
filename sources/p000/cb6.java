package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cb6 extends mh5 {
    private static final cb6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private ta6 zzg;
    private xg5 zzh;
    private xg5 zzi;

    static {
        cb6 cb6Var = new cb6();
        zzc = cb6Var;
        mh5.m7487l(cb6.class, cb6Var);
    }

    public cb6() {
        ah5 ah5Var = xg5.f18961b;
        this.zzh = ah5Var;
        this.zzi = ah5Var;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m1908A(cb6 cb6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        cb6Var.zzi = xg5Var;
    }

    /* JADX INFO: renamed from: B */
    public static bb6 m1909B() {
        return (bb6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: C */
    public static cb6 m1910C() {
        return zzc;
    }

    /* JADX INFO: renamed from: E */
    public static di5 m1911E() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: v */
    public static cb6 m1912v(xg5 xg5Var, hh5 hh5Var) {
        return (cb6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m1914x(cb6 cb6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        cb6Var.zzh = xg5Var;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m1915y(cb6 cb6Var, ta6 ta6Var) {
        cb6Var.zzg = ta6Var;
        cb6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: D */
    public final xg5 m1916D() {
        return this.zzh;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (db6.f3574a[i - 1]) {
            case 1:
                return new cb6();
            case 2:
                return new bb6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (cb6.class) {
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
    public final xg5 m1917t() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: u */
    public final int m1918u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: z */
    public final ta6 m1919z() {
        ta6 ta6Var = this.zzg;
        return ta6Var == null ? ta6.m10001z() : ta6Var;
    }
}
