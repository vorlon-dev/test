package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hf6 extends mh5 {
    private static final hf6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private sf6 zzg;
    private xg5 zzh = xg5.f18961b;

    static {
        hf6 hf6Var = new hf6();
        zzc = hf6Var;
        mh5.m7487l(hf6.class, hf6Var);
    }

    /* JADX INFO: renamed from: u */
    public static hf6 m4510u(xg5 xg5Var, hh5 hh5Var) {
        return (hf6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m4511v(hf6 hf6Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        hf6Var.zzh = ah5Var;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m4512w(hf6 hf6Var, sf6 sf6Var) {
        hf6Var.zzg = sf6Var;
        hf6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: x */
    public static gf6 m4513x() {
        return (gf6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (kf6.f9185a[i - 1]) {
            case 1:
                return new hf6();
            case 2:
                return new gf6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (hf6.class) {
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
    public final int m4514t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final sf6 m4515y() {
        sf6 sf6Var = this.zzg;
        return sf6Var == null ? sf6.m9834w() : sf6Var;
    }

    /* JADX INFO: renamed from: z */
    public final xg5 m4516z() {
        return this.zzh;
    }
}
