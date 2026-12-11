package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z96 {

    /* JADX INFO: renamed from: a */
    public final p16 f20394a;

    /* JADX INFO: renamed from: b */
    public final o95 f20395b;

    public z96(p16 p16Var, o95 o95Var) {
        this.f20394a = p16Var;
        if (o95Var != null) {
            this.f20395b = o95Var;
        } else {
            C0522cg.m1954n("Null extensionRegistryLite");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z96)) {
            return false;
        }
        z96 z96Var = (z96) obj;
        return this.f20394a.equals(z96Var.f20394a) && this.f20395b.equals(z96Var.f20395b);
    }

    public final int hashCode() {
        return this.f20395b.hashCode() ^ ((this.f20394a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String string = this.f20394a.toString();
        int length = string.length();
        String string2 = this.f20395b.toString();
        StringBuilder sb = new StringBuilder(length + 53 + string2.length() + 1);
        ba0.m1356B(sb, "ProtoSerializer{defaultValue=", string, ", extensionRegistryLite=", string2);
        sb.append("}");
        return sb.toString();
    }
}
