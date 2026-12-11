package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class re3 {

    /* JADX INFO: renamed from: a */
    public final String f14719a;

    /* JADX INFO: renamed from: b */
    public final Long f14720b;

    public re3(String str, Long l) {
        this.f14719a = str;
        this.f14720b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re3)) {
            return false;
        }
        re3 re3Var = (re3) obj;
        return this.f14719a.equals(re3Var.f14719a) && this.f14720b.equals(re3Var.f14720b);
    }

    public final int hashCode() {
        return this.f14720b.hashCode() + (this.f14719a.hashCode() * 31);
    }

    public final String toString() {
        return "Preference(key=" + this.f14719a + ", value=" + this.f14720b + ')';
    }
}
