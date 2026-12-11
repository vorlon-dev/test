package p000;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a92 implements ListIterator {

    /* JADX INFO: renamed from: a */
    public boolean f160a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ListIterator f161b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ b92 f162c;

    public a92(b92 b92Var, ListIterator listIterator) {
        this.f161b = listIterator;
        this.f162c = b92Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f161b;
        listIterator.add(obj);
        listIterator.previous();
        this.f160a = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f161b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f161b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.f161b;
        if (listIterator.hasPrevious()) {
            this.f160a = true;
            return listIterator.previous();
        }
        qg1.m9207o();
        return null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f162c.m1346a(this.f161b.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.f161b;
        if (listIterator.hasNext()) {
            this.f160a = true;
            return listIterator.next();
        }
        qg1.m9207o();
        return null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        jd1.m6401A(this.f160a, "no calls to next() since the last call to remove()");
        this.f161b.remove();
        this.f160a = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        jd1.m6454z(this.f160a);
        this.f161b.set(obj);
    }
}
