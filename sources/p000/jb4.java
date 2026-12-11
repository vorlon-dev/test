package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jb4 {

    /* JADX INFO: renamed from: a */
    public final String f8323a;

    /* JADX INFO: renamed from: b */
    public final int f8324b;

    /* JADX INFO: renamed from: c */
    public final int f8325c;

    public jb4(String str, int i, int i2) {
        str.getClass();
        this.f8323a = str;
        this.f8324b = i;
        this.f8325c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb4)) {
            return false;
        }
        jb4 jb4Var = (jb4) obj;
        return nz1.m7903b(this.f8323a, jb4Var.f8323a) && this.f8324b == jb4Var.f8324b && this.f8325c == jb4Var.f8325c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8325c) + ((Integer.hashCode(this.f8324b) + (this.f8323a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.f8323a);
        sb.append(", generation=");
        sb.append(this.f8324b);
        sb.append(", systemId=");
        return ba0.m1378q(sb, this.f8325c, ')');
    }
}
