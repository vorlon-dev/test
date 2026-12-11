package p000;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ru5 extends aa5 {
    private static final ru5 zzg;
    private static volatile qb5 zzh;
    private int zzb;
    private int zze;
    private la5 zzf = sa5.f15308e;

    static {
        ru5 ru5Var = new ru5();
        zzg = ru5Var;
        aa5.m272o(ru5.class, ru5Var);
    }

    /* JADX INFO: renamed from: y */
    public static qu5 m9660y() {
        return (qu5) zzg.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final void m9661A(List list) {
        RandomAccess randomAccess = this.zzf;
        if (!((p85) randomAccess).f13257a) {
            sa5 sa5Var = (sa5) randomAccess;
            int i = sa5Var.f15310c;
            this.zzf = sa5Var.zzg(i + i);
        }
        o85.m8007d(list, this.zzf);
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
            return new wb5(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ru5();
        }
        if (i2 == 4) {
            return new qu5(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzh;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (ru5.class) {
            try {
                y95Var = zzh;
                if (y95Var == null) {
                    y95Var = new y95(zzg);
                    zzh = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m9662t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m9663u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final List m9664v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final int m9665w() {
        return ((sa5) this.zzf).size();
    }

    /* JADX INFO: renamed from: x */
    public final long m9666x(int i) {
        return ((sa5) this.zzf).m9784b(i);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m9667z(int i) {
        this.zzb |= 1;
        this.zze = i;
    }
}
