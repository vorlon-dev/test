package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sq3 extends y63 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final y63 f15645a;

    public sq3(y63 y63Var) {
        this.f15645a = y63Var;
    }

    @Override // p000.y63
    /* JADX INFO: renamed from: a */
    public final y63 mo9632a() {
        return this.f15645a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f15645a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sq3) {
            return this.f15645a.equals(((sq3) obj).f15645a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f15645a.hashCode();
    }

    public final String toString() {
        return this.f15645a + ".reverse()";
    }
}
