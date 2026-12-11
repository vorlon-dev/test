package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n86 extends mh5 {
    private static final n86 zzc;
    private static volatile di5 zzd;
    private int zze;
    private s86 zzf;
    private int zzg;

    static {
        n86 n86Var = new n86();
        zzc = n86Var;
        mh5.m7487l(n86.class, n86Var);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m7682v(n86 n86Var, s86 s86Var) {
        n86Var.zzf = s86Var;
        n86Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static l86 m7683w() {
        return (l86) zzc.m7493o();
    }

    /* JADX INFO: renamed from: x */
    public static n86 m7684x() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (k86.f9020a[i - 1]) {
            case 1:
                return new n86();
            case 2:
                return new l86(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (n86.class) {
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
    public final int m7685t() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: y */
    public final s86 m7686y() {
        s86 s86Var = this.zzf;
        return s86Var == null ? s86.m9770w() : s86Var;
    }
}
