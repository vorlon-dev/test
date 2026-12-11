package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w86 extends mh5 {
    private static final w86 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private c96 zzg;
    private xg5 zzh = xg5.f18961b;

    static {
        w86 w86Var = new w86();
        zzc = w86Var;
        mh5.m7487l(w86.class, w86Var);
    }

    /* JADX INFO: renamed from: A */
    public static di5 m10888A() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: u */
    public static w86 m10889u(xg5 xg5Var, hh5 hh5Var) {
        return (w86) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m10890v(w86 w86Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        w86Var.zzh = ah5Var;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m10891w(w86 w86Var, c96 c96Var) {
        w86Var.zzg = c96Var;
        w86Var.zze |= 1;
    }

    /* JADX INFO: renamed from: x */
    public static v86 m10892x() {
        return (v86) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (u86.f16836a[i - 1]) {
            case 1:
                return new w86();
            case 2:
                return new v86(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (w86.class) {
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
    public final int m10893t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final c96 m10894y() {
        c96 c96Var = this.zzg;
        return c96Var == null ? c96.m1888w() : c96Var;
    }

    /* JADX INFO: renamed from: z */
    public final xg5 m10895z() {
        return this.zzh;
    }
}
