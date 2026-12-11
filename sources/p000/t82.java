package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t82 extends u82 {

    /* JADX INFO: renamed from: a */
    public final hf0 f15945a;

    public t82(hf0 hf0Var) {
        this.f15945a = hf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t82.class != obj.getClass()) {
            return false;
        }
        return this.f15945a.equals(((t82) obj).f15945a);
    }

    public final int hashCode() {
        return this.f15945a.hashCode() + (t82.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f15945a + '}';
    }
}
