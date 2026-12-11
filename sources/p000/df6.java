package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class df6 extends mh5 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3648a = 0;
    private static final df6 zzc;
    private static volatile di5 zzd;
    private String zze = "";
    private ph5 zzf = ei5.f4422e;

    static {
        df6 df6Var = new df6();
        zzc = df6Var;
        mh5.m7487l(df6.class, df6Var);
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ff6.f4986a[i - 1]) {
            case 1:
                return new df6();
            case 2:
                return new ea6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zze", "zzf", sd6.class});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (df6.class) {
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
