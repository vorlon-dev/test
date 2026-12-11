package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zf5 extends mo4 implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f20486b;

    /* JADX INFO: renamed from: c */
    public int f20487c;

    /* JADX INFO: renamed from: d */
    public final id5 f20488d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf5(id5 id5Var, int i) {
        super(2);
        int size = id5Var.size();
        oq4.m8595e0(i, size);
        this.f20486b = size;
        this.f20487c = i;
        this.f20488d = id5Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m11976a(int i) {
        return this.f20488d.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f20487c < this.f20486b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20487c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f20487c;
        this.f20487c = i + 1;
        return m11976a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20487c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f20487c - 1;
        this.f20487c = i;
        return m11976a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20487c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
