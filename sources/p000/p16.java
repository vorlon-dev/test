package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p16 extends aa5 {
    private static final p16 zze;
    private static volatile qb5 zzf;
    private ya5 zzb = ya5.f19560b;

    static {
        p16 p16Var = new p16();
        zze = p16Var;
        aa5.m272o(p16.class, p16Var);
    }

    /* JADX INFO: renamed from: u */
    public static p16 m8722u() {
        return zze;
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
            return new wb5(zze, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"zzb", l16.f9618a});
        }
        if (i2 == 3) {
            return new p16();
        }
        if (i2 == 4) {
            return new n16(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzf;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (p16.class) {
            try {
                y95Var = zzf;
                if (y95Var == null) {
                    y95Var = new y95(zze);
                    zzf = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: t */
    public final k16 m8723t(String str, k16 k16Var) {
        str.getClass();
        k16 k16Var2 = (k16) this.zzb.get(str);
        return k16Var2 != null ? k16Var2 : k16Var;
    }

    /* JADX INFO: renamed from: v */
    public final ya5 m8724v() {
        ya5 ya5Var = this.zzb;
        if (!ya5Var.f19561a) {
            this.zzb = ya5Var.m11570a();
        }
        return this.zzb;
    }
}
