package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w06 extends aa5 {
    private static final ia5 zzl = new t06(0);
    private static final w06 zzq;
    private static volatile qb5 zzr;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private ma5 zzi;
    private ma5 zzj;
    private ha5 zzk;
    private b16 zzm;
    private boolean zzn;
    private boolean zzo;
    private q06 zzp;
    private v85 zze = v85.f17534b;
    private String zzg = "";

    static {
        w06 w06Var = new w06();
        zzq = w06Var;
        aa5.m272o(w06.class, w06Var);
    }

    public w06() {
        ub5 ub5Var = ub5.f16878e;
        this.zzi = ub5Var;
        this.zzj = ub5Var;
        this.zzk = ca5.f2146e;
    }

    /* JADX INFO: renamed from: G */
    public static u06 m10796G() {
        return (u06) zzq.m281j();
    }

    /* JADX INFO: renamed from: H */
    public static w06 m10797H() {
        return zzq;
    }

    /* JADX INFO: renamed from: A */
    public final List m10798A() {
        return new ja5(this.zzk, zzl);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m10799B() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final b16 m10800C() {
        b16 b16Var = this.zzm;
        return b16Var == null ? b16.m1310v() : b16Var;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m10801D() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m10802E() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: F */
    public final q06 m10803F() {
        q06 q06Var = this.zzp;
        return q06Var == null ? q06.m9017u() : q06Var;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m10804I(long j) {
        this.zzb |= 8;
        this.zzh = j;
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
            return new wb5(zzq, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", j85.f8261b, "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new w06();
        }
        if (i2 == 4) {
            return new u06(zzq);
        }
        if (i2 == 5) {
            return zzq;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzr;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (w06.class) {
            try {
                y95Var = zzr;
                if (y95Var == null) {
                    y95Var = new y95(zzq);
                    zzr = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m10805t() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final v85 m10806u() {
        return this.zze;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m10807v() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: w */
    public final String m10808w() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: x */
    public final long m10809x() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: y */
    public final ma5 m10810y() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: z */
    public final ma5 m10811z() {
        return this.zzj;
    }
}
