package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class js3 {
    public static final is3 Companion = new is3();

    /* JADX INFO: renamed from: a */
    public final boolean f8673a;

    /* JADX INFO: renamed from: b */
    public final boolean f8674b;

    /* JADX INFO: renamed from: c */
    public final boolean f8675c;

    /* JADX INFO: renamed from: d */
    public final boolean f8676d;

    /* JADX INFO: renamed from: e */
    public final boolean f8677e;

    public js3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f8673a = z;
        this.f8674b = z2;
        this.f8675c = z3;
        this.f8676d = z4;
        this.f8677e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js3)) {
            return false;
        }
        js3 js3Var = (js3) obj;
        return this.f8673a == js3Var.f8673a && this.f8674b == js3Var.f8674b && this.f8675c == js3Var.f8675c && this.f8676d == js3Var.f8676d && this.f8677e == js3Var.f8677e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8677e) + n32.m7626b(n32.m7626b(n32.m7626b(Boolean.hashCode(this.f8673a) * 31, 31, this.f8674b), 31, this.f8675c), 31, this.f8676d);
    }

    public final String toString() {
        return "SafOptions(requested=" + this.f8673a + ", lifetimeGrant=" + this.f8674b + ", readWrite=" + this.f8675c + ", autoPersist=" + this.f8676d + ", copiesToCache=" + this.f8677e + ")";
    }
}
