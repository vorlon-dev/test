package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jo4 {

    /* JADX INFO: renamed from: f */
    public static final jo4 f8592f = new jo4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f8593a;

    /* JADX INFO: renamed from: b */
    public int[] f8594b;

    /* JADX INFO: renamed from: c */
    public Object[] f8595c;

    /* JADX INFO: renamed from: d */
    public int f8596d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f8597e;

    public jo4(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f8593a = i;
        this.f8594b = iArr;
        this.f8595c = objArr;
        this.f8597e = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m6556a(int i) {
        int[] iArr = this.f8594b;
        if (i > iArr.length) {
            int i2 = this.f8593a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f8594b = Arrays.copyOf(iArr, i);
            this.f8595c = Arrays.copyOf(this.f8595c, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m6557b() {
        int iM1737h;
        int iM1739j;
        int iM1737h2;
        int i = this.f8596d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f8593a; i3++) {
            int i4 = this.f8594b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f8595c[i3]).getClass();
                    iM1737h2 = c10.m1737h(i5) + 8;
                } else if (i6 == 2) {
                    iM1737h2 = c10.m1735f(i5, (C1454fu) this.f8595c[i3]);
                } else if (i6 == 3) {
                    iM1737h = c10.m1737h(i5) * 2;
                    iM1739j = ((jo4) this.f8595c[i3]).m6557b();
                } else {
                    if (i6 != 5) {
                        a34.m140m(yz1.m11816b());
                        return 0;
                    }
                    ((Integer) this.f8595c[i3]).getClass();
                    iM1737h2 = c10.m1737h(i5) + 4;
                }
                i2 = iM1737h2 + i2;
            } else {
                long jLongValue = ((Long) this.f8595c[i3]).longValue();
                iM1737h = c10.m1737h(i5);
                iM1739j = c10.m1739j(jLongValue);
            }
            i2 = iM1739j + iM1737h + i2;
        }
        this.f8596d = i2;
        return i2;
    }

    /* JADX INFO: renamed from: c */
    public final void m6558c(int i, Object obj) {
        if (!this.f8597e) {
            qg1.m9196d();
            return;
        }
        m6556a(this.f8593a + 1);
        int[] iArr = this.f8594b;
        int i2 = this.f8593a;
        iArr[i2] = i;
        this.f8595c[i2] = obj;
        this.f8593a = i2 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m6559d(r55 r55Var) {
        if (this.f8593a == 0) {
            return;
        }
        r55Var.getClass();
        c10 c10Var = (c10) r55Var.f14600b;
        for (int i = 0; i < this.f8593a; i++) {
            int i2 = this.f8594b[i];
            Object obj = this.f8595c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                c10Var.m1744E(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                c10Var.m1760t(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                c10Var.m1756p(i3, (C1454fu) obj);
            } else if (i4 == 3) {
                c10Var.m1741B(i3, 3);
                ((jo4) obj).m6559d(r55Var);
                c10Var.m1741B(i3, 4);
            } else {
                if (i4 != 5) {
                    qg1.m9205m(yz1.m11816b());
                    return;
                }
                c10Var.m1758r(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jo4)) {
            return false;
        }
        jo4 jo4Var = (jo4) obj;
        int i = this.f8593a;
        if (i == jo4Var.f8593a) {
            int[] iArr = this.f8594b;
            int[] iArr2 = jo4Var.f8594b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f8595c;
            Object[] objArr2 = jo4Var.f8595c;
            int i3 = this.f8593a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f8593a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.f8594b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f8595c;
        int i6 = this.f8593a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
