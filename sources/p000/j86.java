package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j86 extends mh5 {
    private static final j86 zzc;
    private static volatile di5 zzd;
    private int zze;
    private int zzf;
    private s86 zzg;
    private xg5 zzh = xg5.f18961b;

    static {
        j86 j86Var = new j86();
        zzc = j86Var;
        mh5.m7487l(j86.class, j86Var);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m6358u(j86 j86Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        j86Var.zzh = ah5Var;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m6359v(j86 j86Var, s86 s86Var) {
        j86Var.zzg = s86Var;
        j86Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static i86 m6360w() {
        return (i86) zzc.m7493o();
    }

    /* JADX INFO: renamed from: x */
    public static j86 m6361x() {
        return zzc;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (h86.f6429a[i - 1]) {
            case 1:
                return new j86();
            case 2:
                return new i86(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (j86.class) {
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
    public final int m6362t() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final s86 m6363y() {
        s86 s86Var = this.zzg;
        return s86Var == null ? s86.m9770w() : s86Var;
    }

    /* JADX INFO: renamed from: z */
    public final xg5 m6364z() {
        return this.zzh;
    }
}
