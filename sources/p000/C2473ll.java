package p000;

/* JADX INFO: renamed from: ll */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2473ll {

    /* JADX INFO: renamed from: a */
    public final String f10038a;

    /* JADX INFO: renamed from: b */
    public final String f10039b;

    public C2473ll(String str, String str2) {
        this.f10038a = str;
        if (str2 != null) {
            this.f10039b = str2;
        } else {
            C0522cg.m1954n("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2473ll)) {
            return false;
        }
        C2473ll c2473ll = (C2473ll) obj;
        return this.f10038a.equals(c2473ll.f10038a) && this.f10039b.equals(c2473ll.f10039b);
    }

    public final int hashCode() {
        return this.f10039b.hashCode() ^ ((this.f10038a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f10038a);
        sb.append(", version=");
        return vc4.m10665r(sb, this.f10039b, "}");
    }
}
