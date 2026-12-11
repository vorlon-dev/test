package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s34 extends xr1 {

    /* JADX INFO: renamed from: d */
    public final transient Object f15166d;

    public s34(Object obj) {
        obj.getClass();
        this.f15166d = obj;
    }

    @Override // p000.xr1, p000.br1
    /* JADX INFO: renamed from: a */
    public final ir1 mo1612a() {
        return ir1.m5738p(this.f15166d);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        objArr[i] = this.f15166d;
        return i + 1;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f15166d.equals(obj);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return false;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return new r02(this.f15166d);
    }

    @Override // p000.xr1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f15166d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f15166d.toString() + ']';
    }
}
