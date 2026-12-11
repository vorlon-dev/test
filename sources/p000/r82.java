package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r82 extends u82 {

    /* JADX INFO: renamed from: a */
    public final hf0 f14652a = hf0.f6585c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r82.class != obj.getClass()) {
            return false;
        }
        return this.f14652a.equals(((r82) obj).f14652a);
    }

    public final int hashCode() {
        return this.f14652a.hashCode() + (r82.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f14652a + '}';
    }
}
