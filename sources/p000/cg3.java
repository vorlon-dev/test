package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cg3 {

    /* JADX INFO: renamed from: a */
    public final String f2240a;

    /* JADX INFO: renamed from: b */
    public final int f2241b;

    /* JADX INFO: renamed from: c */
    public final int f2242c;

    /* JADX INFO: renamed from: d */
    public final boolean f2243d;

    public cg3(String str, int i, int i2, boolean z) {
        this.f2240a = str;
        this.f2241b = i;
        this.f2242c = i2;
        this.f2243d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg3)) {
            return false;
        }
        cg3 cg3Var = (cg3) obj;
        return this.f2240a.equals(cg3Var.f2240a) && this.f2241b == cg3Var.f2241b && this.f2242c == cg3Var.f2242c && this.f2243d == cg3Var.f2243d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2243d) + ((Integer.hashCode(this.f2242c) + ((Integer.hashCode(this.f2241b) + (this.f2240a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessDetails(processName=");
        sb.append(this.f2240a);
        sb.append(", pid=");
        sb.append(this.f2241b);
        sb.append(", importance=");
        sb.append(this.f2242c);
        sb.append(", isDefaultProcess=");
        return n32.m7637m(sb, this.f2243d, ')');
    }
}
