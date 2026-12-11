package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r16 {

    /* JADX INFO: renamed from: a */
    public final n06 f14523a;

    /* JADX INFO: renamed from: b */
    public final tj3 f14524b;

    public r16(n06 n06Var, tj3 tj3Var) {
        this.f14523a = n06Var;
        this.f14524b = tj3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r16) {
            r16 r16Var = (r16) obj;
            n06 n06Var = r16Var.f14523a;
            n06 n06Var2 = this.f14523a;
            if (n06Var2 != null ? n06Var2 == n06Var : n06Var == null) {
                return this.f14524b == r16Var.f14524b;
            }
        }
        return false;
    }

    public final int hashCode() {
        n06 n06Var = this.f14523a;
        return this.f14524b.hashCode() ^ (((n06Var == null ? 0 : n06Var.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f14523a);
        String string = this.f14524b.toString();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 52 + string.length() + 1);
        ba0.m1356B(sb, "SnapshotBlobAndResult{snapshotBlob=", strValueOf, ", snapshotResult=", string);
        sb.append("}");
        return sb.toString();
    }
}
