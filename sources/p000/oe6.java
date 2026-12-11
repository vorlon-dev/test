package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oe6 extends mh5 {
    private static final oe6 zzc;
    private static volatile di5 zzd;
    private String zze = "";

    static {
        oe6 oe6Var = new oe6();
        zzc = oe6Var;
        mh5.m7487l(oe6.class, oe6Var);
    }

    /* JADX INFO: renamed from: t */
    public static ne6 m8117t() {
        return (ne6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static oe6 m8118u(xg5 xg5Var, hh5 hh5Var) {
        return (oe6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m8119v(oe6 oe6Var, String str) {
        Objects.requireNonNull(str);
        oe6Var.zze = str;
    }

    /* JADX INFO: renamed from: w */
    public static oe6 m8120w() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (me6.f10534a[i - 1]) {
            case 1:
                return new oe6();
            case 2:
                return new ne6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (oe6.class) {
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

    /* JADX INFO: renamed from: x */
    public final String m8121x() {
        return this.zze;
    }
}
