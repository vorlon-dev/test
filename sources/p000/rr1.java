package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rr1 extends br1 {

    /* JADX INFO: renamed from: b */
    public final transient kr1 f14960b;

    public rr1(kr1 kr1Var) {
        this.f14960b = kr1Var;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        fr1 fr1VarListIterator = ((ir1) this.f14960b.f9414e.values()).listIterator(0);
        while (fr1VarListIterator.hasNext()) {
            i = ((br1) fr1VarListIterator.next()).mo1579b(i, objArr);
        }
        return i;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f14960b.mo6906b(obj);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        kr1 kr1Var = this.f14960b;
        kr1Var.getClass();
        return new pr1(kr1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f14960b.f9415f;
    }
}
