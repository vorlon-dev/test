package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pj5 extends zi5 {

    /* JADX INFO: renamed from: e */
    public final transient bj5 f13500e;

    /* JADX INFO: renamed from: f */
    public final transient mj5 f13501f;

    public pj5(bj5 bj5Var, mj5 mj5Var) {
        super(1);
        this.f13500e = bj5Var;
        this.f13501f = mj5Var;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: b */
    public final int mo3123b(Object[] objArr) {
        return this.f13501f.mo3123b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f13500e.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return (zf5) this.f13501f.listIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f13500e.f1583f;
    }
}
