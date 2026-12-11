package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dr1 implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final dr1 f3871c = new dr1(new int[0]);

    /* JADX INFO: renamed from: a */
    public final int[] f3872a;

    /* JADX INFO: renamed from: b */
    public final int f3873b;

    public dr1(int[] iArr) {
        int length = iArr.length;
        this.f3872a = iArr;
        this.f3873b = length;
    }

    public final boolean equals(Object obj) {
        dr1 dr1Var;
        int i;
        int i2;
        if (obj == this) {
            return true;
        }
        if ((obj instanceof dr1) && (i2 = this.f3873b) == (i = (dr1Var = (dr1) obj).f3873b)) {
            for (int i3 = 0; i3 < i2; i3++) {
                jd1.m6446r(i3, i2);
                int i4 = this.f3872a[i3];
                jd1.m6446r(i3, i);
                if (i4 == dr1Var.f3872a[i3]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f3873b; i2++) {
            i = (i * 31) + this.f3872a[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.f3873b;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.f3872a;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
