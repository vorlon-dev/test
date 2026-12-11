package p000;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jx1 {

    /* JADX INFO: renamed from: e */
    public static final jx1 f8769e = new jx1(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f8770a;

    /* JADX INFO: renamed from: b */
    public final int f8771b;

    /* JADX INFO: renamed from: c */
    public final int f8772c;

    /* JADX INFO: renamed from: d */
    public final int f8773d;

    public jx1(int i, int i2, int i3, int i4) {
        this.f8770a = i;
        this.f8771b = i2;
        this.f8772c = i3;
        this.f8773d = i4;
    }

    /* JADX INFO: renamed from: a */
    public static jx1 m6611a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f8769e : new jx1(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static jx1 m6612b(Insets insets) {
        return m6611a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: c */
    public final Insets m6613c() {
        return AbstractC3041yc.m11575d(this.f8770a, this.f8771b, this.f8772c, this.f8773d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jx1.class != obj.getClass()) {
            return false;
        }
        jx1 jx1Var = (jx1) obj;
        return this.f8773d == jx1Var.f8773d && this.f8770a == jx1Var.f8770a && this.f8772c == jx1Var.f8772c && this.f8771b == jx1Var.f8771b;
    }

    public final int hashCode() {
        return (((((this.f8770a * 31) + this.f8771b) * 31) + this.f8772c) * 31) + this.f8773d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f8770a);
        sb.append(", top=");
        sb.append(this.f8771b);
        sb.append(", right=");
        sb.append(this.f8772c);
        sb.append(", bottom=");
        return ba0.m1378q(sb, this.f8773d, '}');
    }
}
