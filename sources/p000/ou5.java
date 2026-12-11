package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ou5 extends aa5 {
    private static final ou5 zzh;
    private static volatile qb5 zzi;
    private la5 zzb;
    private la5 zze;
    private ma5 zzf;
    private ma5 zzg;

    static {
        ou5 ou5Var = new ou5();
        zzh = ou5Var;
        aa5.m272o(ou5.class, ou5Var);
    }

    public ou5() {
        sa5 sa5Var = sa5.f15308e;
        this.zzb = sa5Var;
        this.zze = sa5Var;
        ub5 ub5Var = ub5.f16878e;
        this.zzf = ub5Var;
        this.zzg = ub5Var;
    }

    /* JADX INFO: renamed from: B */
    public static mu5 m8680B() {
        return (mu5) zzh.m281j();
    }

    /* JADX INFO: renamed from: C */
    public static ou5 m8681C() {
        return zzh;
    }

    /* JADX INFO: renamed from: A */
    public final int m8682A() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: D */
    public final void m8683D(Iterable iterable) {
        RandomAccess randomAccess = this.zzb;
        if (!((p85) randomAccess).f13257a) {
            sa5 sa5Var = (sa5) randomAccess;
            int i = sa5Var.f15310c;
            this.zzb = sa5Var.zzg(i + i);
        }
        o85.m8007d(iterable, this.zzb);
    }

    /* JADX INFO: renamed from: E */
    public final void m8684E() {
        this.zzb = sa5.f15308e;
    }

    /* JADX INFO: renamed from: F */
    public final void m8685F(List list) {
        RandomAccess randomAccess = this.zze;
        if (!((p85) randomAccess).f13257a) {
            sa5 sa5Var = (sa5) randomAccess;
            int i = sa5Var.f15310c;
            this.zze = sa5Var.zzg(i + i);
        }
        o85.m8007d(list, this.zze);
    }

    /* JADX INFO: renamed from: G */
    public final void m8686G() {
        this.zze = sa5.f15308e;
    }

    /* JADX INFO: renamed from: H */
    public final void m8687H(ArrayList arrayList) {
        ma5 ma5Var = this.zzf;
        if (!((p85) ma5Var).f13257a) {
            this.zzf = vc4.m10667t(ma5Var);
        }
        o85.m8007d(arrayList, this.zzf);
    }

    /* JADX INFO: renamed from: I */
    public final void m8688I() {
        this.zzf = ub5.f16878e;
    }

    /* JADX INFO: renamed from: J */
    public final void m8689J(Iterable iterable) {
        ma5 ma5Var = this.zzg;
        if (!((p85) ma5Var).f13257a) {
            this.zzg = vc4.m10667t(ma5Var);
        }
        o85.m8007d(iterable, this.zzg);
    }

    /* JADX INFO: renamed from: K */
    public final void m8690K() {
        this.zzg = ub5.f16878e;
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
            return new wb5(zzh, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zze", "zzf", mt5.class, "zzg", ru5.class});
        }
        if (i2 == 3) {
            return new ou5();
        }
        if (i2 == 4) {
            return new mu5(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzi;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (ou5.class) {
            try {
                y95Var = zzi;
                if (y95Var == null) {
                    y95Var = new y95(zzh);
                    zzi = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final List m8691t() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: u */
    public final int m8692u() {
        return ((sa5) this.zzb).size();
    }

    /* JADX INFO: renamed from: v */
    public final List m8693v() {
        return this.zze;
    }

    /* JADX INFO: renamed from: w */
    public final int m8694w() {
        return ((sa5) this.zze).size();
    }

    /* JADX INFO: renamed from: x */
    public final ma5 m8695x() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: y */
    public final int m8696y() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: z */
    public final ma5 m8697z() {
        return this.zzg;
    }
}
