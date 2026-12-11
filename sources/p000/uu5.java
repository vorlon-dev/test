package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uu5 extends aa5 {
    private static final uu5 zzh;
    private static volatile qb5 zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        uu5 uu5Var = new uu5();
        zzh = uu5Var;
        aa5.m272o(uu5.class, uu5Var);
    }

    /* JADX INFO: renamed from: u */
    public static su5 m10460u() {
        return (su5) zzh.m281j();
    }

    /* JADX INFO: renamed from: v */
    public static uu5 m10461v() {
        return zzh;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m10462A(int i) {
        this.zzg = i - 1;
        this.zzb |= 4;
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
            return new wb5(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", j85.f8274o, "zzf", j85.f8272m, "zzg", j85.f8273n});
        }
        if (i2 == 3) {
            return new uu5();
        }
        if (i2 == 4) {
            return new su5(zzh);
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
        synchronized (uu5.class) {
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
    public final int m10463t() {
        int iM10655h = vc4.m10655h(this.zzf);
        if (iM10655h == 0) {
            return 1;
        }
        return iM10655h;
    }

    /* JADX INFO: renamed from: w */
    public final void m10464w(int i) {
        this.zzf = vc4.m10658k(i);
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: x */
    public final int m10465x() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0017 A[PHI: r2
  0x0017: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:7:0x0009, B:11:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: y */
    public final int m10466y() {
        int i;
        int i2 = this.zzg;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i3 = 5;
                        if (i2 != 4) {
                            i = i2 != 5 ? 0 : 6;
                        } else {
                            i = i3;
                        }
                    }
                } else {
                    i = i3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m10467z(int i) {
        this.zze = i - 1;
        this.zzb |= 1;
    }
}
