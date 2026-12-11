package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z43 {

    /* JADX INFO: renamed from: a */
    public final gc2 f20297a;

    /* JADX INFO: renamed from: b */
    public final String f20298b;

    public z43(gc2 gc2Var, String str) {
        gc2Var.getClass();
        str.getClass();
        this.f20297a = gc2Var;
        this.f20298b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z43)) {
            return false;
        }
        z43 z43Var = (z43) obj;
        return this.f20297a == z43Var.f20297a && this.f20298b.equals(z43Var.f20298b);
    }

    public final int hashCode() {
        return this.f20298b.hashCode() + (this.f20297a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OneSignalLogEvent(level=");
        sb.append(this.f20297a);
        sb.append(", entry=");
        return ba0.m1379r(sb, this.f20298b, ')');
    }
}
