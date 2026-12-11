package p000;

/* JADX INFO: renamed from: gl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1485gl extends pv0 {

    /* JADX INFO: renamed from: a */
    public final C1445fl f5989a;

    public C1485gl(C1445fl c1445fl) {
        this.f5989a = c1445fl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pv0)) {
            return false;
        }
        return this.f5989a.equals(((C1485gl) ((pv0) obj)).f5989a);
    }

    public final int hashCode() {
        return this.f5989a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f5989a + "}";
    }
}
