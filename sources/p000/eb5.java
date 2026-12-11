package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eb5 extends hd5 {

    /* JADX INFO: renamed from: e */
    public final transient hd5 f4230e;

    public eb5(hd5 hd5Var) {
        super(0);
        this.f4230e = hd5Var;
    }

    @Override // p000.hd5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f4230e.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        hd5 hd5Var = this.f4230e;
        nz1.m7899O(i, hd5Var.size());
        return hd5Var.get((hd5Var.size() - 1) - i);
    }

    @Override // p000.hd5
    /* JADX INFO: renamed from: i */
    public final hd5 mo3355i() {
        return this.f4230e;
    }

    @Override // p000.hd5, java.util.List
    public final int indexOf(Object obj) {
        hd5 hd5Var = this.f4230e;
        int iLastIndexOf = hd5Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (hd5Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p000.hd5, java.util.List
    /* JADX INFO: renamed from: j */
    public final hd5 subList(int i, int i2) {
        hd5 hd5Var = this.f4230e;
        nz1.m7900P(i, i2, hd5Var.size());
        return hd5Var.subList(hd5Var.size() - i2, hd5Var.size() - i).mo3355i();
    }

    @Override // p000.hd5, java.util.List
    public final int lastIndexOf(Object obj) {
        hd5 hd5Var = this.f4230e;
        int iIndexOf = hd5Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (hd5Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4230e.size();
    }
}
