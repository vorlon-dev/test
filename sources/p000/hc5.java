package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hc5 {

    /* JADX INFO: renamed from: f */
    public static final hc5 f6502f = new hc5(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f6503a;

    /* JADX INFO: renamed from: b */
    public int[] f6504b;

    /* JADX INFO: renamed from: c */
    public Object[] f6505c;

    /* JADX INFO: renamed from: d */
    public int f6506d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f6507e;

    public hc5(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6503a = i;
        this.f6504b = iArr;
        this.f6505c = objArr;
        this.f6507e = z;
    }

    /* JADX INFO: renamed from: a */
    public static hc5 m4477a() {
        return new hc5(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: b */
    public final void m4478b(l95 l95Var) {
        j95 j95Var = (j95) l95Var.f9750b;
        if (this.f6503a != 0) {
            for (int i = 0; i < this.f6503a; i++) {
                int i2 = this.f6504b[i];
                Object obj = this.f6505c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    j95Var.mo251h(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    j95Var.mo252i(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    j95Var.mo255l(i4, (v85) obj);
                } else if (i3 == 3) {
                    j95Var.mo247d(i4, 3);
                    ((hc5) obj).m4478b(l95Var);
                    j95Var.mo247d(i4, 4);
                } else {
                    if (i3 != 5) {
                        qg1.m9205m(new na5());
                        return;
                    }
                    j95Var.mo250g(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m4479c() {
        int iM6370a;
        int iM6371b;
        int iM6370a2;
        int i = this.f6506d;
        if (i != -1) {
            return i;
        }
        int iM10660m = 0;
        for (int i2 = 0; i2 < this.f6503a; i2++) {
            int i3 = this.f6504b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        v85 v85Var = (v85) this.f6505c[i2];
                        int iM6370a3 = j95.m6370a(i6);
                        int iMo9762b = v85Var.mo9762b();
                        iM10660m = vc4.m10660m(iMo9762b, iMo9762b, iM6370a3, iM10660m);
                    } else if (i5 == 3) {
                        int iM6370a4 = j95.m6370a(i4 << 3);
                        iM6370a = iM6370a4 + iM6370a4;
                        iM6371b = ((hc5) this.f6505c[i2]).m4479c();
                    } else {
                        if (i5 != 5) {
                            a34.m140m(new na5());
                            return 0;
                        }
                        ((Integer) this.f6505c[i2]).getClass();
                        iM6370a2 = j95.m6370a(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.f6505c[i2]).getClass();
                    iM6370a2 = j95.m6370a(i4 << 3) + 8;
                }
                iM10660m = iM6370a2 + iM10660m;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.f6505c[i2]).longValue();
                iM6370a = j95.m6370a(i7);
                iM6371b = j95.m6371b(jLongValue);
            }
            iM10660m = iM6371b + iM6370a + iM10660m;
        }
        this.f6506d = iM10660m;
        return iM10660m;
    }

    /* JADX INFO: renamed from: d */
    public final void m4480d(int i, Object obj) {
        if (!this.f6507e) {
            qg1.m9196d();
            return;
        }
        m4481e(this.f6503a + 1);
        int[] iArr = this.f6504b;
        int i2 = this.f6503a;
        iArr[i2] = i;
        this.f6505c[i2] = obj;
        this.f6503a = i2 + 1;
    }

    /* JADX INFO: renamed from: e */
    public final void m4481e(int i) {
        int[] iArr = this.f6504b;
        if (i > iArr.length) {
            int i2 = this.f6503a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f6504b = Arrays.copyOf(iArr, i);
            this.f6505c = Arrays.copyOf(this.f6505c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof hc5)) {
            hc5 hc5Var = (hc5) obj;
            int i = this.f6503a;
            if (i == hc5Var.f6503a) {
                int[] iArr = this.f6504b;
                int[] iArr2 = hc5Var.f6504b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.f6505c;
                Object[] objArr2 = hc5Var.f6505c;
                int i3 = this.f6503a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6503a;
        int i2 = i + 527;
        int[] iArr = this.f6504b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.f6505c;
        int i6 = this.f6503a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
