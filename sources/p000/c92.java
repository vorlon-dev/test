package p000;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c92 extends gk4 implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2124b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractList f2125c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c92(AbstractList abstractList, ListIterator listIterator, int i) {
        super(listIterator);
        this.f2124b = i;
        this.f2125c = abstractList;
    }

    @Override // p000.gk4
    /* JADX INFO: renamed from: a */
    public final Object mo1876a(Object obj) {
        int i = this.f2124b;
        AbstractList abstractList = this.f2125c;
        switch (i) {
            case 0:
                return ((d92) abstractList).f3528b.apply(obj);
            default:
                return ((e92) abstractList).f4159b.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f5974a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f5974a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo1876a(((ListIterator) this.f5974a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f5974a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
