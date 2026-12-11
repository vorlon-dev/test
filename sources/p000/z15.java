package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z15 {

    /* JADX INFO: renamed from: a */
    public final int f20214a;

    /* JADX INFO: renamed from: b */
    public final long f20215b;

    public z15(int i, long j) {
        this.f20214a = i;
        this.f20215b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z15)) {
            return false;
        }
        z15 z15Var = (z15) obj;
        return this.f20214a == z15Var.f20214a && this.f20215b == z15Var.f20215b;
    }

    public final int hashCode() {
        long j = this.f20215b;
        return ((this.f20214a ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append(this.f20214a);
        sb.append(", eventTimestamp=");
        return n32.m7635k(sb, this.f20215b, "}");
    }
}
