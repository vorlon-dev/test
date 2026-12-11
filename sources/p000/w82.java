package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w82 {

    /* JADX INFO: renamed from: a */
    public final kx4 f18146a;

    /* JADX INFO: renamed from: b */
    public final String f18147b;

    public w82(kx4 kx4Var, String str) {
        this.f18146a = kx4Var;
        this.f18147b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w82)) {
            return false;
        }
        w82 w82Var = (w82) obj;
        return this.f18146a == w82Var.f18146a && this.f18147b.equals(w82Var.f18147b);
    }

    public final int hashCode() {
        return this.f18147b.hashCode() + (System.identityHashCode(this.f18146a) * 31);
    }
}
