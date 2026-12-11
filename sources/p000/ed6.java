package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ed6 extends mh5 {
    private static final ed6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private uc6 zzg;
    private xg5 zzh = xg5.f18961b;

    static {
        ed6 ed6Var = new ed6();
        zzc = ed6Var;
        mh5.m7487l(ed6.class, ed6Var);
    }

    /* JADX INFO: renamed from: A */
    public static dd6 m3361A() {
        return (dd6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: B */
    public static ed6 m3362B() {
        return zzc;
    }

    /* JADX INFO: renamed from: t */
    public static di5 m3363t() {
        return (di5) zzc.mo1410d(7);
    }

    /* JADX INFO: renamed from: v */
    public static ed6 m3364v(xg5 xg5Var, hh5 hh5Var) {
        return (ed6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m3366x(ed6 ed6Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        ed6Var.zzh = ah5Var;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m3367y(ed6 ed6Var, uc6 uc6Var) {
        ed6Var.zzg = uc6Var;
        ed6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: C */
    public final xg5 m3368C() {
        return this.zzh;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (cd6.f2188a[i - 1]) {
            case 1:
                return new ed6();
            case 2:
                return new dd6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (ed6.class) {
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
    public final int m3369u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: z */
    public final uc6 m3370z() {
        uc6 uc6Var = this.zzg;
        return uc6Var == null ? uc6.m10360A() : uc6Var;
    }
}
