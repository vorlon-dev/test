package p000;

/* JADX INFO: renamed from: vj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2921vj extends bc0 {

    /* JADX INFO: renamed from: a */
    public final int f17723a;

    public C2921vj(int i) {
        this.f17723a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bc0) {
            if (this.f17723a == ((C2921vj) ((bc0) obj)).f17723a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17723a ^ 1000003;
    }

    public final String toString() {
        return n32.m7630f(this.f17723a, "}", new StringBuilder("ProfilingTrigger{trigger="));
    }
}
