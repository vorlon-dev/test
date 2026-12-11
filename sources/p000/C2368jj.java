package p000;

/* JADX INFO: renamed from: jj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2368jj extends e00 {

    /* JADX INFO: renamed from: a */
    public final C1483gj f8493a;

    public C2368jj(C1483gj c1483gj) {
        this.f8493a = c1483gj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e00)) {
            return false;
        }
        e00 e00Var = (e00) obj;
        Object obj2 = d00.f3344a;
        if (obj2.equals(obj2)) {
            return this.f8493a.equals(((C2368jj) e00Var).f8493a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8493a.hashCode() ^ ((d00.f3344a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + d00.f3344a + ", androidClientInfo=" + this.f8493a + "}";
    }
}
