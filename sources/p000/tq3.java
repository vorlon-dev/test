package p000;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tq3 implements ListIterator, h42 {

    /* JADX INFO: renamed from: a */
    public final ListIterator f16335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ nh2 f16336b;

    public tq3(nh2 nh2Var, int i) {
        this.f16336b = nh2Var;
        List list = (List) nh2Var.f11158b;
        if (i >= 0 && i <= nh2Var.mo2843a()) {
            this.f16335a = list.listIterator(nh2Var.mo2843a() - i);
            return;
        }
        StringBuilder sbM7639o = n32.m7639o(i, "Position index ", " must be in range [");
        sbM7639o.append(new ey1(0, nh2Var.mo2843a(), 1));
        sbM7639o.append("].");
        throw new IndexOutOfBoundsException(sbM7639o.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f16335a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f16335a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f16335a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return (this.f16336b.size() - 1) - this.f16335a.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f16335a.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.f16336b.size() - 1) - this.f16335a.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
