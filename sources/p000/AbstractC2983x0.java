package p000;

import java.util.ListIterator;

/* JADX INFO: renamed from: x0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2983x0 extends mo4 implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f18635b;

    /* JADX INFO: renamed from: c */
    public int f18636c;

    public AbstractC2983x0(int i, int i2) {
        super(0);
        jd1.m6450v(i2, i);
        this.f18635b = i;
        this.f18636c = i2;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo3853a(int i);

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f18636c < this.f18635b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18636c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f18636c;
        this.f18636c = i + 1;
        return mo3853a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18636c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f18636c - 1;
        this.f18636c = i;
        return mo3853a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18636c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
