package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class id6 extends mh5 {
    private static final id6 zzc;
    private static volatile di5 zzd;
    private String zze = "";
    private xg5 zzf = xg5.f18961b;
    private int zzg;

    static {
        id6 id6Var = new id6();
        zzc = id6Var;
        mh5.m7487l(id6.class, id6Var);
    }

    /* JADX INFO: renamed from: t */
    public static hd6 m4905t() {
        return (hd6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: u */
    public static void m4906u(id6 id6Var, int i) {
        int i2;
        if (i == 6) {
            oh5.m8141c();
            throw null;
        }
        switch (i) {
            case 1:
                i2 = 0;
                break;
            case 2:
                i2 = 1;
                break;
            case 3:
                i2 = 2;
                break;
            case 4:
                i2 = 3;
                break;
            case 5:
                i2 = 4;
                break;
            case 6:
                i2 = -1;
                break;
            default:
                throw null;
        }
        id6Var.zzg = i2;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m4907v(id6 id6Var, String str) {
        Objects.requireNonNull(str);
        id6Var.zze = str;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m4908w(id6 id6Var, xg5 xg5Var) {
        Objects.requireNonNull(xg5Var);
        id6Var.zzf = xg5Var;
    }

    /* JADX INFO: renamed from: y */
    public static id6 m4909y() {
        return zzc;
    }

    /* JADX INFO: renamed from: A */
    public final String m4910A() {
        return this.zze;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (gd6.f5812a[i - 1]) {
            case 1:
                return new id6();
            case 2:
                return new hd6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (id6.class) {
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

    /* JADX WARN: Code duplicated, block: B:13:0x0014 A[PHI: r1
  0x0014: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:5:0x0006, B:9:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: x */
    public final int m4911x() {
        int i = this.zzg;
        int i2 = 1;
        if (i != 0) {
            int i3 = 2;
            if (i != 1) {
                i2 = 3;
                if (i != 2) {
                    i3 = 4;
                    if (i != 3) {
                        i2 = i != 4 ? 0 : 5;
                    } else {
                        i2 = i3;
                    }
                }
            } else {
                i2 = i3;
            }
        }
        if (i2 == 0) {
            return 6;
        }
        return i2;
    }

    /* JADX INFO: renamed from: z */
    public final xg5 m4912z() {
        return this.zzf;
    }
}
