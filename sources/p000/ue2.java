package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ue2 extends re2 {
    public static final te2 Companion = new te2();

    /* JADX INFO: renamed from: d */
    public static final ue2 f16936d = new ue2(1, 0);

    public final boolean equals(Object obj) {
        if (!(obj instanceof ue2)) {
            return false;
        }
        if (isEmpty() && ((ue2) obj).isEmpty()) {
            return true;
        }
        ue2 ue2Var = (ue2) obj;
        return this.f14716a == ue2Var.f14716a && this.f14717b == ue2Var.f14717b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.f14717b) + (Long.hashCode(this.f14716a) * 31);
    }

    public final boolean isEmpty() {
        return this.f14716a > this.f14717b;
    }

    public final String toString() {
        return this.f14716a + ".." + this.f14717b;
    }
}
