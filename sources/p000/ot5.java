package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ot5 extends aa5 {
    private static final ot5 zzm;
    private static volatile qb5 zzn;
    private int zzb;
    private ma5 zze = ub5.f16878e;
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    static {
        ot5 ot5Var = new ot5();
        zzm = ot5Var;
        aa5.m272o(ot5.class, ot5Var);
    }

    /* JADX INFO: renamed from: J */
    public static nt5 m8651J() {
        return (nt5) zzm.m281j();
    }

    /* JADX INFO: renamed from: A */
    public final long m8652A() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m8653B() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final long m8654C() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m8655D() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: E */
    public final int m8656E() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m8657F() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final long m8658G() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m8659H() {
        return (this.zzb & 64) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final long m8660I() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m8661K(int i, tt5 tt5Var) {
        m8672u();
        this.zze.set(i, tt5Var);
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m8662L(tt5 tt5Var) {
        tt5Var.getClass();
        m8672u();
        this.zze.add(tt5Var);
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m8663M(Iterable iterable) {
        m8672u();
        o85.m8007d(iterable, this.zze);
    }

    /* JADX INFO: renamed from: N */
    public final void m8664N() {
        this.zze = ub5.f16878e;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m8665O(int i) {
        m8672u();
        this.zze.remove(i);
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m8666P(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m8667Q(long j) {
        this.zzb |= 2;
        this.zzg = j;
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m8668R(long j) {
        this.zzb |= 4;
        this.zzh = j;
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m8669S(long j) {
        this.zzb |= 16;
        this.zzj = j;
    }

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ void m8670T(long j) {
        this.zzb |= 32;
        this.zzk = j;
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
            return new wb5(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zze", tt5.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new ot5();
        }
        if (i2 == 4) {
            return new nt5(zzm);
        }
        if (i2 == 5) {
            return zzm;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzn;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (ot5.class) {
            try {
                y95Var = zzn;
                if (y95Var == null) {
                    y95Var = new y95(zzm);
                    zzn = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m8671t(long j) {
        this.zzb |= 64;
        this.zzl = j;
    }

    /* JADX INFO: renamed from: u */
    public final void m8672u() {
        ma5 ma5Var = this.zze;
        if (((p85) ma5Var).f13257a) {
            return;
        }
        this.zze = vc4.m10667t(ma5Var);
    }

    /* JADX INFO: renamed from: v */
    public final List m8673v() {
        return this.zze;
    }

    /* JADX INFO: renamed from: w */
    public final int m8674w() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: x */
    public final tt5 m8675x(int i) {
        return (tt5) this.zze.get(i);
    }

    /* JADX INFO: renamed from: y */
    public final String m8676y() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m8677z() {
        return (this.zzb & 2) != 0;
    }
}
