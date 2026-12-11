package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s76 extends mh5 {
    private static final s76 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private xg5 zzg = xg5.f18961b;
    private z76 zzh;

    static {
        s76 s76Var = new s76();
        zzc = s76Var;
        mh5.m7487l(s76.class, s76Var);
    }

    /* JADX INFO: renamed from: A */
    public static di5 m9753A() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: u */
    public static s76 m9754u(xg5 xg5Var, hh5 hh5Var) {
        return (s76) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m9755v(s76 s76Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        s76Var.zzg = ah5Var;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m9756w(s76 s76Var, z76 z76Var) {
        s76Var.zzh = z76Var;
        s76Var.zze |= 1;
    }

    /* JADX INFO: renamed from: x */
    public static r76 m9757x() {
        return (r76) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (q76.f13960a[i - 1]) {
            case 1:
                return new s76();
            case 2:
                return new r76(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (s76.class) {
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
    public final int m9758t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final z76 m9759y() {
        z76 z76Var = this.zzh;
        return z76Var == null ? z76.m11898w() : z76Var;
    }

    /* JADX INFO: renamed from: z */
    public final xg5 m9760z() {
        return this.zzg;
    }
}
