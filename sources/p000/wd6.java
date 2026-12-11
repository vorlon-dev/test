package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wd6 extends mh5 {
    private static final wd6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private id6 zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        wd6 wd6Var = new wd6();
        zzc = wd6Var;
        mh5.m7487l(wd6.class, wd6Var);
    }

    /* JADX INFO: renamed from: B */
    public static vd6 m10985B() {
        return (vd6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m10987w(wd6 wd6Var, id6 id6Var) {
        wd6Var.zzf = id6Var;
        wd6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: A */
    public final int m10990A() {
        int i = this.zzg;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                i2 = 3;
                if (i != 2) {
                    i2 = i != 3 ? 0 : 4;
                }
            } else {
                i2 = 2;
            }
        }
        if (i2 == 0) {
            return 5;
        }
        return i2;
    }

    /* JADX INFO: renamed from: C */
    public final int m10991C() {
        int iM10654g = vc4.m10654g(this.zzi);
        if (iM10654g == 0) {
            return 7;
        }
        return iM10654g;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ud6.f16930a[i - 1]) {
            case 1:
                return new wd6();
            case 2:
                return new vd6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (wd6.class) {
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
    public final boolean m10992t() {
        return (this.zze & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m10993u() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: z */
    public final id6 m10994z() {
        id6 id6Var = this.zzf;
        return id6Var == null ? id6.m4909y() : id6Var;
    }
}
