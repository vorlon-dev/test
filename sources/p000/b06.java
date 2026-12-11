package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b06 {

    /* JADX INFO: renamed from: b */
    public static final b06 f1241b;

    /* JADX INFO: renamed from: a */
    public final cs1 f1242a;

    static {
        int i = cs1.f3228f;
        f1241b = new b06(cn3.f2363w);
    }

    public b06(cs1 cs1Var) {
        this.f1242a = cs1Var;
    }

    /* JADX INFO: renamed from: a */
    public static b06 m1307a(y85 y85Var) throws pa5 {
        String strMo10859L;
        long j;
        a06 a06Var;
        int iMo10872c0 = y85Var.mo10872c0();
        if (iMo10872c0 < 0) {
            nl5.m7799g("Negative number of flags");
            return null;
        }
        int i = cs1.f3228f;
        zr1 zr1Var = new zr1();
        long j2 = 0;
        for (int i2 = 0; i2 < iMo10872c0; i2++) {
            long jMo10875e0 = y85Var.mo10875e0();
            int i3 = (int) jMo10875e0;
            long j3 = jMo10875e0 >>> 3;
            if (j3 == 0) {
                j = 0;
                strMo10859L = y85Var.mo10859L();
            } else {
                long j4 = j3 + j2;
                if (j4 > 2305843009213693951L) {
                    nl5.m7799g("Flag name larger than max size");
                    return null;
                }
                strMo10859L = null;
                j = j4;
            }
            int i4 = i3 & 7;
            if (i4 == 0 || i4 == 1) {
                a06Var = new a06(i4, j, 0L, null, strMo10859L);
            } else if (i4 == 2) {
                a06Var = new a06(i4, j, y85Var.mo10875e0(), null, strMo10859L);
            } else if (i4 == 3) {
                a06Var = new a06(i4, j, Double.doubleToRawLongBits(y85Var.mo10886v()), null, strMo10859L);
            } else if (i4 == 4) {
                a06Var = new a06(i4, j, 0L, y85Var.mo10859L(), strMo10859L);
            } else {
                if (i4 != 5) {
                    nl5.m7799g(vc4.m10663p(i4, "Unrecognized flag type ", new StringBuilder(String.valueOf(i4).length() + 23)));
                    return null;
                }
                a06Var = new a06(i4, j, 0L, y85Var.mo10862Q(), strMo10859L);
            }
            long j5 = a06Var.f14a;
            if (j5 != 0) {
                j2 = j5;
            }
            zr1Var.m12027c(a06Var);
        }
        return new b06(zr1Var.m12032i());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b06)) {
            return false;
        }
        return this.f1242a.equals(((b06) obj).f1242a);
    }

    public final int hashCode() {
        cs1 cs1Var = this.f1242a;
        cs1Var.getClass();
        return oq4.m8610t(cs1Var);
    }
}
