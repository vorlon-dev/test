package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ps2 {

    /* JADX INFO: renamed from: a */
    public final boolean f13606a;

    /* JADX INFO: renamed from: b */
    public final boolean f13607b;

    /* JADX INFO: renamed from: c */
    public final boolean f13608c;

    /* JADX INFO: renamed from: d */
    public final boolean f13609d;

    public ps2(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f13606a = z;
        this.f13607b = z2;
        this.f13608c = z3;
        this.f13609d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps2)) {
            return false;
        }
        ps2 ps2Var = (ps2) obj;
        return this.f13606a == ps2Var.f13606a && this.f13607b == ps2Var.f13607b && this.f13608c == ps2Var.f13608c && this.f13609d == ps2Var.f13609d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final int hashCode() {
        boolean z = this.f13606a;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = r1 * 31;
        boolean z2 = this.f13607b;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.f13608c;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z4 = this.f13609d;
        return i3 + (z4 ? 1 : z4);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkState(isConnected=");
        sb.append(this.f13606a);
        sb.append(", isValidated=");
        sb.append(this.f13607b);
        sb.append(", isMetered=");
        sb.append(this.f13608c);
        sb.append(", isNotRoaming=");
        return n32.m7637m(sb, this.f13609d, ')');
    }
}
