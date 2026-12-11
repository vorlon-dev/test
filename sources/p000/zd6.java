package p000;

import java.io.ByteArrayInputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zd6 extends mh5 {
    private static final zd6 zzc;
    private static volatile di5 zzd;
    private int zze;
    private ph5 zzf = ei5.f4422e;

    static {
        zd6 zd6Var = new zd6();
        zzc = zd6Var;
        mh5.m7487l(zd6.class, zd6Var);
    }

    /* JADX INFO: renamed from: u */
    public static zd6 m11960u(ByteArrayInputStream byteArrayInputStream, hh5 hh5Var) throws th5 {
        mh5 mh5VarM7484g = mh5.m7484g(zzc, new ch5(byteArrayInputStream), hh5Var);
        mh5.m7488m(mh5VarM7484g);
        return (zd6) mh5VarM7484g;
    }

    /* JADX INFO: renamed from: v */
    public static zd6 m11961v(byte[] bArr, hh5 hh5Var) {
        return (zd6) mh5.m7486i(zzc, bArr, hh5Var);
    }

    /* JADX INFO: renamed from: x */
    public static void m11963x(zd6 zd6Var, wd6 wd6Var) {
        ph5 ph5Var = zd6Var.zzf;
        if (!((ei5) ph5Var).f4423a) {
            ei5 ei5Var = (ei5) ph5Var;
            zd6Var.zzf = ei5Var.m3415b(ei5Var.f4425c << 1);
        }
        ((ei5) zd6Var.zzf).add(wd6Var);
    }

    /* JADX INFO: renamed from: z */
    public static xd6 m11964z() {
        return (xd6) zzc.m7493o();
    }

    /* JADX INFO: renamed from: A */
    public final ph5 m11965A() {
        return this.zzf;
    }

    @Override // p000.mh5
    /* JADX INFO: renamed from: d */
    public final Object mo1410d(int i) {
        di5 lh5Var;
        switch (ud6.f16930a[i - 1]) {
            case 1:
                return new zd6();
            case 2:
                return new xd6(zzc);
            case 3:
                return new hi5(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", wd6.class});
            case 4:
                return zzc;
            case 5:
                di5 di5Var = zzd;
                if (di5Var != null) {
                    return di5Var;
                }
                synchronized (zd6.class) {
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
    public final int m11966t() {
        return ((ei5) this.zzf).size();
    }

    /* JADX INFO: renamed from: y */
    public final int m11967y() {
        return this.zze;
    }
}
