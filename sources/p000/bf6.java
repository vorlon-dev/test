package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bf6 extends mh5 {
    private static final bf6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private String zzf = "";
    private od6 zzg;

    static {
        bf6 bf6Var = new bf6();
        zzc = bf6Var;
        mh5.m7487l(bf6.class, bf6Var);
    }

    /* JADX INFO: renamed from: u */
    public static bf6 m1445u(xg5 xg5Var, hh5 hh5Var) {
        return (bf6) mh5.m7485h(zzc, xg5Var, hh5Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m1446v(bf6 bf6Var, String str) {
        Objects.requireNonNull(str);
        bf6Var.zzf = str;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m1447w(bf6 bf6Var, od6 od6Var) {
        Objects.requireNonNull(od6Var);
        bf6Var.zzg = od6Var;
        bf6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: x */
    public static af6 m1448x() {
        return (af6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: y */
    public static bf6 m1449y() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ze6.f20469a[i - 1]) {
            case 1:
                return new bf6();
            case 2:
                return new af6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (bf6.class) {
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
    public final od6 m1450t() {
        od6 od6Var = this.zzg;
        return od6Var == null ? od6.m8042z() : od6Var;
    }

    /* JADX INFO: renamed from: z */
    public final String m1451z() {
        return this.zzf;
    }
}
