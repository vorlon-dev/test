package p000;

/* JADX INFO: renamed from: ul */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2877ul {

    /* JADX INFO: renamed from: a */
    public final Integer f17065a;

    public C2877ul(Integer num) {
        this.f17065a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2877ul) {
            return this.f17065a.equals(((C2877ul) obj).f17065a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17065a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f17065a + "}";
    }
}
