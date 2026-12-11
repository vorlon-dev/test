package p000;

/* JADX INFO: renamed from: yk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3050yk extends vc0 {

    /* JADX INFO: renamed from: a */
    public final String f19803a;

    public C3050yk(String str) {
        this.f19803a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vc0)) {
            return false;
        }
        return this.f19803a.equals(((C3050yk) ((vc0) obj)).f19803a);
    }

    public final int hashCode() {
        return this.f19803a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return vc4.m10665r(new StringBuilder("User{identifier="), this.f19803a, "}");
    }
}
