package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oj5 extends mo4 implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f11877b;

    /* JADX INFO: renamed from: c */
    public int f11878c;

    /* JADX INFO: renamed from: d */
    public final zj5 f11879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj5(zj5 zj5Var, int i) {
        super(3);
        int size = zj5Var.size();
        if (i < 0 || i > size) {
            C0522cg.m1949i(rl5.m9577N(i, size, "index"));
            throw null;
        }
        this.f11877b = size;
        this.f11878c = i;
        this.f11879d = zj5Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m8151a(int i) {
        return this.f11879d.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11878c < this.f11877b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11878c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f11878c;
        this.f11878c = i + 1;
        return m8151a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11878c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f11878c - 1;
        this.f11878c = i;
        return m8151a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11878c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
