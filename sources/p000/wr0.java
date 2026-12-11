package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wr0 {

    /* JADX INFO: renamed from: a */
    public final String f18512a;

    public wr0(String str) {
        if (str != null) {
            this.f18512a = str;
        } else {
            C0522cg.m1954n("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr0)) {
            return false;
        }
        return this.f18512a.equals(((wr0) obj).f18512a);
    }

    public final int hashCode() {
        return this.f18512a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return vc4.m10665r(new StringBuilder("Encoding{name=\""), this.f18512a, "\"}");
    }
}
