package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fa5 extends mo4 implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f4917b;

    /* JADX INFO: renamed from: c */
    public int f4918c;

    /* JADX INFO: renamed from: d */
    public final hd5 f4919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa5(hd5 hd5Var, int i) {
        super(1);
        int size = hd5Var.size();
        if (i < 0 || i > size) {
            C0522cg.m1949i(nz1.m7901Q(i, size, "index"));
            throw null;
        }
        this.f4917b = size;
        this.f4918c = i;
        this.f4919d = hd5Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3588a(int i) {
        return this.f4919d.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f4918c < this.f4917b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4918c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f4918c;
        this.f4918c = i + 1;
        return m3588a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4918c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f4918c - 1;
        this.f4918c = i;
        return m3588a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4918c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
