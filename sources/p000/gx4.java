package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gx4 {

    /* JADX INFO: renamed from: a */
    public final String f6232a;

    /* JADX INFO: renamed from: b */
    public final int f6233b;

    public gx4(String str, int i) {
        str.getClass();
        this.f6232a = str;
        this.f6233b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx4)) {
            return false;
        }
        gx4 gx4Var = (gx4) obj;
        return nz1.m7903b(this.f6232a, gx4Var.f6232a) && this.f6233b == gx4Var.f6233b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6233b) + (this.f6232a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.f6232a);
        sb.append(", generation=");
        return ba0.m1378q(sb, this.f6233b, ')');
    }
}
