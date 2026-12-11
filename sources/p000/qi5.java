package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qi5 {

    /* JADX INFO: renamed from: f */
    public static final qi5 f14179f = new qi5(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f14180a;

    /* JADX INFO: renamed from: b */
    public int[] f14181b;

    /* JADX INFO: renamed from: c */
    public Object[] f14182c;

    /* JADX INFO: renamed from: d */
    public int f14183d = -1;

    /* JADX INFO: renamed from: e */
    public boolean f14184e;

    public qi5(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f14180a = i;
        this.f14181b = iArr;
        this.f14182c = objArr;
        this.f14184e = z;
    }

    /* JADX INFO: renamed from: e */
    public static qi5 m9221e() {
        return new qi5(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m9222a() {
        int iM11316H;
        int iM11315C;
        int i = this.f14183d;
        if (i != -1) {
            return i;
        }
        int iM10670w = 0;
        for (int i2 = 0; i2 < this.f14180a; i2++) {
            int i3 = this.f14181b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 == 1) {
                    ((Long) this.f14182c[i2]).getClass();
                    iM10670w = vc4.m10670w(i4 << 3, 8, iM10670w);
                } else if (i5 == 2) {
                    iM10670w = xj0.m11314B(i4, (xg5) this.f14182c[i2]) + iM10670w;
                } else if (i5 == 3) {
                    iM11316H = xj0.m11316H(i4 << 3) << 1;
                    iM11315C = ((qi5) this.f14182c[i2]).m9222a();
                } else {
                    if (i5 != 5) {
                        a34.m140m(th5.m10040a());
                        return 0;
                    }
                    ((Integer) this.f14182c[i2]).getClass();
                    iM10670w = vc4.m10670w(i4 << 3, 4, iM10670w);
                }
            } else {
                long jLongValue = ((Long) this.f14182c[i2]).longValue();
                iM11316H = xj0.m11316H(i4 << 3);
                iM11315C = xj0.m11315C(jLongValue);
            }
            iM10670w = iM11315C + iM11316H + iM10670w;
        }
        this.f14183d = iM10670w;
        return iM10670w;
    }

    /* JADX INFO: renamed from: b */
    public final void m9223b(int i) {
        int[] iArr = this.f14181b;
        if (i > iArr.length) {
            int i2 = this.f14180a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f14181b = Arrays.copyOf(iArr, i);
            this.f14182c = Arrays.copyOf(this.f14182c, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9224c(int i, Object obj) {
        if (!this.f14184e) {
            qg1.m9196d();
            return;
        }
        m9223b(this.f14180a + 1);
        int[] iArr = this.f14181b;
        int i2 = this.f14180a;
        iArr[i2] = i;
        this.f14182c[i2] = obj;
        this.f14180a = i2 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m9225d(m75 m75Var) {
        xj0 xj0Var = (xj0) m75Var.f10401b;
        if (this.f14180a == 0) {
            return;
        }
        for (int i = 0; i < this.f14180a; i++) {
            int i2 = this.f14181b[i];
            Object obj = this.f14182c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                xj0Var.mo3105y(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                xj0Var.mo3097o(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                xj0Var.mo3099q(i3, (xg5) obj);
            } else if (i4 == 3) {
                xj0Var.mo3091E(i3, 3);
                ((qi5) obj).m9225d(m75Var);
                xj0Var.mo3091E(i3, 4);
            } else {
                if (i4 != 5) {
                    qg1.m9205m(th5.m10040a());
                    return;
                }
                xj0Var.mo3096n(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof qi5)) {
            return false;
        }
        qi5 qi5Var = (qi5) obj;
        int i = this.f14180a;
        if (i == qi5Var.f14180a) {
            int[] iArr = this.f14181b;
            int[] iArr2 = qi5Var.f14181b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f14182c;
            Object[] objArr2 = qi5Var.f14182c;
            int i3 = this.f14180a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f14180a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f14181b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f14182c;
        int i6 = this.f14180a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
