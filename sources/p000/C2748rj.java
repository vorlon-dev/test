package p000;

/* JADX INFO: renamed from: rj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2748rj extends yb0 {

    /* JADX INFO: renamed from: a */
    public final String f14791a;

    /* JADX INFO: renamed from: b */
    public final String f14792b;

    public C2748rj(String str, String str2) {
        this.f14791a = str;
        this.f14792b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yb0)) {
            return false;
        }
        C2748rj c2748rj = (C2748rj) ((yb0) obj);
        return this.f14791a.equals(c2748rj.f14791a) && this.f14792b.equals(c2748rj.f14792b);
    }

    public final int hashCode() {
        return this.f14792b.hashCode() ^ ((this.f14791a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAttribute{key=");
        sb.append(this.f14791a);
        sb.append(", value=");
        return vc4.m10665r(sb, this.f14792b, "}");
    }
}
