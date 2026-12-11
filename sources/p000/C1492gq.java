package p000;

import android.graphics.Rect;

/* JADX INFO: renamed from: gq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1492gq {

    /* JADX INFO: renamed from: a */
    public final int f6067a;

    /* JADX INFO: renamed from: b */
    public final int f6068b;

    /* JADX INFO: renamed from: c */
    public final int f6069c;

    /* JADX INFO: renamed from: d */
    public final int f6070d;

    public C1492gq(Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        this.f6067a = i;
        this.f6068b = i2;
        this.f6069c = i3;
        this.f6070d = i4;
        if (i > i3) {
            C0522cg.m1951k(n32.m7628d(i, i3, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i2 <= i4) {
            return;
        }
        C0522cg.m1951k(n32.m7628d(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final Rect m4240a() {
        return new Rect(this.f6067a, this.f6068b, this.f6069c, this.f6070d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1492gq.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C1492gq c1492gq = (C1492gq) obj;
        return this.f6067a == c1492gq.f6067a && this.f6068b == c1492gq.f6068b && this.f6069c == c1492gq.f6069c && this.f6070d == c1492gq.f6070d;
    }

    public final int hashCode() {
        return (((((this.f6067a * 31) + this.f6068b) * 31) + this.f6069c) * 31) + this.f6070d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1492gq.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f6067a);
        sb.append(',');
        sb.append(this.f6068b);
        sb.append(',');
        sb.append(this.f6069c);
        sb.append(',');
        return n32.m7630f(this.f6070d, "] }", sb);
    }
}
