package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class de6 extends mh5 {
    private static final de6 zzc;
    private static volatile di5 zzd;
    private String zze = "";
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        de6 de6Var = new de6();
        zzc = de6Var;
        mh5.m7487l(de6.class, de6Var);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3060u(de6 de6Var, String str) {
        Objects.requireNonNull(str);
        de6Var.zze = str;
    }

    /* JADX INFO: renamed from: x */
    public static ce6 m3063x() {
        return (ce6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (be6.f1493a[i - 1]) {
            case 1:
                return new de6();
            case 2:
                return new ce6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (de6.class) {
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
}
