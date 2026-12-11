package p000;

/* JADX INFO: renamed from: uj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2875uj extends cc0 {

    /* JADX INFO: renamed from: a */
    public final C2921vj f17037a;

    public C2875uj(C2921vj c2921vj) {
        this.f17037a = c2921vj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cc0)) {
            return false;
        }
        return this.f17037a.equals(((C2875uj) ((cc0) obj)).f17037a);
    }

    public final int hashCode() {
        return this.f17037a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ProfilingManagerInfo{profilingTrigger=" + this.f17037a + "}";
    }
}
