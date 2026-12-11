package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fe6 extends mh5 {
    private static final fe6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private ph5 zzf = ei5.f4422e;

    static {
        fe6 fe6Var = new fe6();
        zzc = fe6Var;
        mh5.m7487l(fe6.class, fe6Var);
    }

    /* JADX INFO: renamed from: u */
    public static void m3604u(fe6 fe6Var, de6 de6Var) {
        ph5 ph5Var = fe6Var.zzf;
        if (!((ei5) ph5Var).f4423a) {
            ei5 ei5Var = (ei5) ph5Var;
            fe6Var.zzf = ei5Var.m3415b(ei5Var.f4425c << 1);
        }
        ((ei5) fe6Var.zzf).add(de6Var);
    }

    /* JADX INFO: renamed from: v */
    public static ee6 m3605v() {
        return (ee6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (be6.f1493a[i - 1]) {
            case 1:
                return new fe6();
            case 2:
                return new ee6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", de6.class});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (fe6.class) {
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
