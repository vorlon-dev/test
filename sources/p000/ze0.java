package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ze0 {

    /* JADX INFO: renamed from: a */
    public final mj3 f20457a;

    /* JADX INFO: renamed from: b */
    public final boolean f20458b;

    public ze0(mj3 mj3Var, boolean z) {
        this.f20457a = mj3Var;
        this.f20458b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ze0) {
            ze0 ze0Var = (ze0) obj;
            if (ze0Var.f20457a.equals(this.f20457a) && ze0Var.f20458b == this.f20458b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f20458b).hashCode() ^ ((this.f20457a.hashCode() ^ 1000003) * 1000003);
    }
}
