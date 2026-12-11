package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class cy1 implements Iterable, h42 {
    public static final by1 Companion = new by1();

    /* JADX INFO: renamed from: a */
    public final int f3315a;

    /* JADX INFO: renamed from: b */
    public final int f3316b;

    /* JADX INFO: renamed from: c */
    public final int f3317c;

    public cy1(int i, int i2, int i3) {
        if (i3 == 0) {
            C0522cg.m1952l("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            C0522cg.m1952l("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f3315a = i;
        this.f3316b = ym4.m11701p(i, i2, i3);
        this.f3317c = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof cy1)) {
            return false;
        }
        if (isEmpty() && ((cy1) obj).isEmpty()) {
            return true;
        }
        cy1 cy1Var = (cy1) obj;
        return this.f3315a == cy1Var.f3315a && this.f3316b == cy1Var.f3316b && this.f3317c == cy1Var.f3317c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f3315a * 31) + this.f3316b) * 31) + this.f3317c;
    }

    public boolean isEmpty() {
        int i = this.f3316b;
        int i2 = this.f3317c;
        int i3 = this.f3315a;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1407ey(this.f3315a, this.f3316b, this.f3317c);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f3316b;
        int i2 = this.f3317c;
        int i3 = this.f3315a;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
