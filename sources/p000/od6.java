package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class od6 extends mh5 {
    private static final od6 zzc;
    private static volatile di5 zzd;
    private String zze = "";
    private xg5 zzf = xg5.f18961b;
    private int zzg;

    static {
        od6 od6Var = new od6();
        zzc = od6Var;
        mh5.m7487l(od6.class, od6Var);
    }

    /* JADX INFO: renamed from: t */
    public static md6 m8036t() {
        return (md6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static md6 m8037u(od6 od6Var) {
        kh5 kh5VarM7493o = zzc.m7493o();
        kh5VarM7493o.m6824a(od6Var);
        return (md6) kh5VarM7493o;
    }

    /* JADX INFO: renamed from: v */
    public static od6 m8038v(byte[] bArr, hh5 hh5Var) {
        return (od6) mh5.m7486i(zzc, bArr, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m8040x(od6 od6Var, String str) {
        Objects.requireNonNull(str);
        od6Var.zze = str;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m8041y(od6 od6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        od6Var.zzf = xg5Var;
    }

    /* JADX INFO: renamed from: z */
    public static od6 m8042z() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final int m8043A() {
        int iM10654g = vc4.m10654g(this.zzg);
        if (iM10654g == 0) {
            return 7;
        }
        return iM10654g;
    }

    /* JADX INFO: renamed from: B */
    public final xg5 m8044B() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: C */
    public final String m8045C() {
        return this.zze;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ld6.f9842a[i - 1]) {
            case 1:
                return new od6();
            case 2:
                return new md6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (od6.class) {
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
