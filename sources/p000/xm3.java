package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xm3 extends xr1 {

    /* JADX INFO: renamed from: d */
    public final transient nr1 f19061d;

    /* JADX INFO: renamed from: e */
    public final transient ym3 f19062e;

    public xm3(nr1 nr1Var, ym3 ym3Var) {
        this.f19061d = nr1Var;
        this.f19062e = ym3Var;
    }

    @Override // p000.xr1, p000.br1
    /* JADX INFO: renamed from: a */
    public final ir1 mo1612a() {
        return this.f19062e;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        return this.f19062e.mo1579b(i, objArr);
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f19061d.get(obj) != null;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return true;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return this.f19062e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((zm3) this.f19061d).f20625f;
    }
}
