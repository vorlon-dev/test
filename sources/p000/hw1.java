package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hw1 {

    /* JADX INFO: renamed from: a */
    public final int f6827a;

    /* JADX INFO: renamed from: b */
    public final Object f6828b;

    public hw1(int i, Object obj) {
        this.f6827a = i;
        this.f6828b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw1)) {
            return false;
        }
        hw1 hw1Var = (hw1) obj;
        return this.f6827a == hw1Var.f6827a && nz1.m7903b(this.f6828b, hw1Var.f6828b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f6827a) * 31;
        Object obj = this.f6828b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f6827a + ", value=" + this.f6828b + ')';
    }
}
