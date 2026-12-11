package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vb6 extends mh5 {
    private static final vb6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private hc6 zzg;
    private xg5 zzh = xg5.f18961b;

    static {
        vb6 vb6Var = new vb6();
        zzc = vb6Var;
        mh5.m7487l(vb6.class, vb6Var);
    }

    /* JADX INFO: renamed from: t */
    public static di5 m10636t() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: v */
    public static vb6 m10637v(xg5 xg5Var, hh5 hh5Var) {
        return (vb6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m10638w(vb6 vb6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        vb6Var.zzh = xg5Var;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m10639x(vb6 vb6Var, hc6 hc6Var) {
        vb6Var.zzg = hc6Var;
        vb6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: y */
    public static tb6 m10640y() {
        return (tb6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: z */
    public static vb6 m10641z() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final hc6 m10642A() {
        hc6 hc6Var = this.zzg;
        return hc6Var == null ? hc6.m4485y() : hc6Var;
    }

    /* JADX INFO: renamed from: B */
    public final xg5 m10643B() {
        return this.zzh;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (yb6.f19573a[i - 1]) {
            case 1:
                return new vb6();
            case 2:
                return new tb6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (vb6.class) {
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

    /* JADX INFO: renamed from: u */
    public final int m10644u() {
        return this.zzf;
    }
}
