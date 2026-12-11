package p000;

import java.io.ByteArrayInputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rb6 extends mh5 {
    private static final rb6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private xg5 zzf = xg5.f18961b;
    private fe6 zzg;

    static {
        rb6 rb6Var = new rb6();
        zzc = rb6Var;
        mh5.m7487l(rb6.class, rb6Var);
    }

    /* JADX INFO: renamed from: t */
    public static rb6 m9489t(ByteArrayInputStream byteArrayInputStream, hh5 hh5Var) throws th5 {
        mh5 mh5VarM7484g = mh5.m7484g(zzc, new ch5(byteArrayInputStream), hh5Var);
        mh5.m7488m(mh5VarM7484g);
        return (rb6) mh5VarM7484g;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m9490u(rb6 rb6Var, ah5 ah5Var) {
        Objects.requireNonNull(ah5Var);
        rb6Var.zzf = ah5Var;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m9491v(rb6 rb6Var, fe6 fe6Var) {
        rb6Var.zzg = fe6Var;
        rb6Var.zze |= 1;
    }

    /* JADX INFO: renamed from: w */
    public static qb6 m9492w() {
        return (qb6) zzc.m7493o();
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (pb6.f13313a[i - 1]) {
            case 1:
                return new rb6();
            case 2:
                return new qb6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (rb6.class) {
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

    /* JADX INFO: renamed from: x */
    public final xg5 m9493x() {
        return this.zzf;
    }
}
