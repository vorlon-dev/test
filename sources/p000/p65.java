package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p65 {

    /* JADX INFO: renamed from: a */
    public final z75 f13190a = z75.f20379b;

    /* JADX INFO: renamed from: b */
    public final String f13191b;

    public p65(String str) {
        this.f13191b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p65)) {
            return false;
        }
        p65 p65Var = (p65) obj;
        return this.f13190a.equals(p65Var.f13190a) && this.f13191b.equals(p65Var.f13191b);
    }

    public final int hashCode() {
        return this.f13191b.hashCode() ^ this.f13190a.hashCode();
    }
}
