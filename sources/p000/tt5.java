package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tt5 extends aa5 {
    private static final tt5 zzk;
    private static volatile qb5 zzl;
    private int zzb;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private ma5 zzj = ub5.f16878e;

    static {
        tt5 tt5Var = new tt5();
        zzk = tt5Var;
        aa5.m272o(tt5.class, tt5Var);
    }

    /* JADX INFO: renamed from: F */
    public static rt5 m10131F() {
        return (rt5) zzk.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final float m10132A() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m10133B() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final double m10134C() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: D */
    public final ma5 m10135D() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: E */
    public final int m10136E() {
        return this.zzj.size();
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m10137G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m10138H(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m10139I() {
        this.zzb &= -3;
        this.zzf = zzk.zzf;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m10140J(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m10141K() {
        this.zzb &= -5;
        this.zzg = 0L;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m10142L(double d) {
        this.zzb |= 16;
        this.zzi = d;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m10143M() {
        this.zzb &= -17;
        this.zzi = 0.0d;
    }

    /* JADX INFO: renamed from: N */
    public final void m10144N(tt5 tt5Var) {
        ma5 ma5Var = this.zzj;
        if (!((p85) ma5Var).f13257a) {
            this.zzj = vc4.m10667t(ma5Var);
        }
        this.zzj.add(tt5Var);
    }

    /* JADX INFO: renamed from: O */
    public final void m10145O(ArrayList arrayList) {
        ma5 ma5Var = this.zzj;
        if (!((p85) ma5Var).f13257a) {
            this.zzj = vc4.m10667t(ma5Var);
        }
        o85.m8007d(arrayList, this.zzj);
    }

    /* JADX INFO: renamed from: P */
    public final void m10146P() {
        this.zzj = ub5.f16878e;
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
            return new wb5(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", tt5.class});
        }
        if (i2 == 3) {
            return new tt5();
        }
        if (i2 == 4) {
            return new rt5(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzl;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (tt5.class) {
            try {
                y95Var = zzl;
                if (y95Var == null) {
                    y95Var = new y95(zzk);
                    zzl = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m10147t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final String m10148u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m10149v() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: w */
    public final String m10150w() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m10151x() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: y */
    public final long m10152y() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m10153z() {
        return (this.zzb & 8) != 0;
    }
}
