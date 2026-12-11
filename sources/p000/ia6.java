package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ia6 extends mh5 {
    private static final ia6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private od6 zzf;

    static {
        ia6 ia6Var = new ia6();
        zzc = ia6Var;
        mh5.m7487l(ia6.class, ia6Var);
    }

    /* JADX INFO: renamed from: t */
    public static ha6 m4888t() {
        return (ha6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m4889u(ia6 ia6Var, od6 od6Var) {
        Objects.requireNonNull(od6Var);
        ia6Var.zzf = od6Var;
        ia6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: v */
    public static ia6 m4890v() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ma6.f10436a[i - 1]) {
            case 1:
                return new ia6();
            case 2:
                return new ha6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (ia6.class) {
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

    /* JADX INFO: renamed from: w */
    public final od6 m4891w() {
        od6 od6Var = this.zzf;
        return od6Var == null ? od6.m8042z() : od6Var;
    }
}
