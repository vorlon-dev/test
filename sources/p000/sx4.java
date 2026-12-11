package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sx4 {

    /* JADX INFO: renamed from: a */
    public String f15747a;

    /* JADX INFO: renamed from: b */
    public int f15748b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx4)) {
            return false;
        }
        sx4 sx4Var = (sx4) obj;
        return nz1.m7903b(this.f15747a, sx4Var.f15747a) && this.f15748b == sx4Var.f15748b;
    }

    public final int hashCode() {
        return ba0.m1357C(this.f15748b) + (this.f15747a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f15747a + ", state=" + vc4.m10645A(this.f15748b) + ')';
    }
}
