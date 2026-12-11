package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ok0 {

    /* JADX INFO: renamed from: a */
    public final String f11884a;

    /* JADX INFO: renamed from: b */
    public final boolean f11885b;

    /* JADX INFO: renamed from: c */
    public final boolean f11886c;

    public ok0(String str, boolean z, boolean z2) {
        str.getClass();
        this.f11884a = str;
        this.f11885b = z;
        this.f11886c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok0)) {
            return false;
        }
        ok0 ok0Var = (ok0) obj;
        return this.f11884a.equals(ok0Var.f11884a) && this.f11885b == ok0Var.f11885b && this.f11886c == ok0Var.f11886c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11886c) + n32.m7626b(this.f11884a.hashCode() * 31, 31, this.f11885b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeferredFeatureActivation(key=");
        sb.append(this.f11884a);
        sb.append(", desiredEnabled=");
        sb.append(this.f11885b);
        sb.append(", latchedEnabled=");
        return n32.m7637m(sb, this.f11886c, ')');
    }
}
