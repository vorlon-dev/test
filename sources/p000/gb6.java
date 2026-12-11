package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gb6 extends mh5 {
    private static final gb6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private xg5 zzg = xg5.f18961b;

    static {
        gb6 gb6Var = new gb6();
        zzc = gb6Var;
        mh5.m7487l(gb6.class, gb6Var);
    }

    /* JADX INFO: renamed from: t */
    public static eb6 m4118t() {
        return (eb6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m4119u(gb6 gb6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        gb6Var.zzg = xg5Var;
    }

    /* JADX INFO: renamed from: x */
    public static gb6 m4122x() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final xg5 m4123A() {
        return this.zzg;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (lb6.f9786a[i - 1]) {
            case 1:
                return new gb6();
            case 2:
                return new eb6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (gb6.class) {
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

    /* JADX INFO: renamed from: y */
    public final mb6 m4124y() {
        mb6 mb6Var;
        int i = this.zze;
        if (i == 0) {
            mb6Var = mb6.UNKNOWN_CURVE;
        } else if (i == 2) {
            mb6Var = mb6.NIST_P256;
        } else if (i == 3) {
            mb6Var = mb6.NIST_P384;
        } else if (i != 4) {
            mb6Var = i != 5 ? null : mb6.CURVE25519;
        } else {
            mb6Var = mb6.NIST_P521;
        }
        return mb6Var == null ? mb6.UNRECOGNIZED : mb6Var;
    }

    /* JADX INFO: renamed from: z */
    public final wb6 m4125z() {
        wb6 wb6VarM10976a = wb6.m10976a(this.zzf);
        return wb6VarM10976a == null ? wb6.UNRECOGNIZED : wb6VarM10976a;
    }
}
