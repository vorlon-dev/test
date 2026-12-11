package p000;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wz5 extends aa5 {
    private static final wz5 zzj;
    private static volatile qb5 zzk;
    private int zzb;
    private long zzh;
    private ya5 zzi = ya5.f19560b;
    private String zze = "";
    private v85 zzf = v85.f17534b;
    private String zzg = "";

    static {
        wz5 wz5Var = new wz5();
        zzj = wz5Var;
        aa5.m272o(wz5.class, wz5Var);
    }

    /* JADX INFO: renamed from: A */
    public static wz5 m11139A() {
        return zzj;
    }

    /* JADX INFO: renamed from: z */
    public static wz5 m11140z(y85 y85Var, o95 o95Var) {
        aa5 aa5VarM280i = zzj.m280i();
        try {
            yb5 yb5VarM10008a = tb5.f16027c.m10008a(aa5VarM280i.getClass());
            a10 a10Var = (a10) y85Var.f19481c;
            if (a10Var == null) {
                a10Var = new a10(y85Var);
            }
            yb5VarM10008a.mo7162d(aa5VarM280i, a10Var, o95Var);
            yb5VarM10008a.mo7166h(aa5VarM280i);
            aa5.m275r(aa5VarM280i);
            return (wz5) aa5VarM280i;
        } catch (dc5 e) {
            throw e.m3039a();
        } catch (pa5 e2) {
            if (e2.f13290a) {
                throw new pa5(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof pa5) {
                throw ((pa5) e3.getCause());
            }
            throw new pa5(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof pa5) {
                throw ((pa5) e4.getCause());
            }
            throw e4;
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
            return new wb5(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", vz5.f17999a});
        }
        if (i2 == 3) {
            return new wz5();
        }
        if (i2 == 4) {
            return new hq5(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzk;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (wz5.class) {
            try {
                y95Var = zzk;
                if (y95Var == null) {
                    y95Var = new y95(zzj);
                    zzk = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final String m11141t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final v85 m11142u() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: v */
    public final String m11143v() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: w */
    public final long m11144w() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: x */
    public final int m11145x() {
        return this.zzi.size();
    }

    /* JADX INFO: renamed from: y */
    public final Map m11146y() {
        return Collections.unmodifiableMap(this.zzi);
    }
}
