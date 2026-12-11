package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l46 extends aa5 {
    private static final l46 zzl;
    private static volatile qb5 zzm;
    private int zzb;
    private boolean zzf;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private ma5 zzg = ub5.f16878e;

    static {
        l46 l46Var = new l46();
        zzl = l46Var;
        aa5.m272o(l46.class, l46Var);
    }

    /* JADX INFO: renamed from: v */
    public static l46 m7090v(InputStream inputStream, o95 o95Var) throws pa5 {
        l46 l46Var = zzl;
        y85 y85VarM11534h = y85.m11534h(inputStream, 4096);
        aa5 aa5VarM280i = l46Var.m280i();
        try {
            yb5 yb5VarM10008a = tb5.f16027c.m10008a(aa5VarM280i.getClass());
            a10 a10Var = (a10) y85VarM11534h.f19481c;
            if (a10Var == null) {
                a10Var = new a10(y85VarM11534h);
            }
            yb5VarM10008a.mo7162d(aa5VarM280i, a10Var, o95Var);
            yb5VarM10008a.mo7166h(aa5VarM280i);
            aa5.m275r(aa5VarM280i);
            return (l46) aa5VarM280i;
        } catch (dc5 e) {
            throw e.m3039a();
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof pa5) {
                throw ((pa5) e2.getCause());
            }
            throw e2;
        } catch (pa5 e3) {
            if (e3.f13290a) {
                throw new pa5(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof pa5) {
                throw ((pa5) e4.getCause());
            }
            throw new pa5(e4.getMessage(), e4);
        }
    }

    @Override // p000.aa5
    /* JADX INFO: renamed from: s */
    public final Object mo285s(int i) {
        qb5 y95Var;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wb5(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", j85.f8261b, "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new l46();
        }
        if (i2 == 4) {
            return new hq5(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzm;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (l46.class) {
            try {
                y95Var = zzm;
                if (y95Var == null) {
                    y95Var = new y95(zzl);
                    zzm = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final String m7091t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7092u() {
        return this.zzf;
    }
}
