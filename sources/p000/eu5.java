package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eu5 extends aa5 {
    private static final eu5 zzi;
    private static volatile qb5 zzj;
    private int zzb;
    private ma5 zze = ub5.f16878e;
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        eu5 eu5Var = new eu5();
        zzi = eu5Var;
        aa5.m272o(eu5.class, eu5Var);
    }

    /* JADX INFO: renamed from: A */
    public static zt5 m3451A() {
        return (zt5) zzi.m281j();
    }

    /* JADX INFO: renamed from: B */
    public static zt5 m3452B(eu5 eu5Var) {
        x95 x95VarM281j = zzi.m281j();
        x95VarM281j.m11223f(eu5Var);
        return (zt5) x95VarM281j;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m3453C(int i, hu5 hu5Var) {
        m3459I();
        this.zze.set(i, hu5Var);
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ void m3454D(hu5 hu5Var) {
        m3459I();
        this.zze.add(hu5Var);
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m3455E(ArrayList arrayList) {
        m3459I();
        o85.m8007d(arrayList, this.zze);
    }

    /* JADX INFO: renamed from: F */
    public final void m3456F() {
        this.zze = ub5.f16878e;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m3457G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m3458H(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: I */
    public final void m3459I() {
        ma5 ma5Var = this.zze;
        if (((p85) ma5Var).f13257a) {
            return;
        }
        this.zze = vc4.m10667t(ma5Var);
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
            return new wb5(zzi, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zze", hu5.class, "zzf", "zzg", "zzh", j85.f8270k});
        }
        if (i2 == 3) {
            return new eu5();
        }
        if (i2 == 4) {
            return new zt5(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzj;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (eu5.class) {
            try {
                y95Var = zzj;
                if (y95Var == null) {
                    y95Var = new y95(zzi);
                    zzj = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final List m3460t() {
        return this.zze;
    }

    /* JADX INFO: renamed from: u */
    public final int m3461u() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: v */
    public final hu5 m3462v(int i) {
        return (hu5) this.zze.get(i);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m3463w() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final String m3464x() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3465y() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final String m3466z() {
        return this.zzg;
    }
}
