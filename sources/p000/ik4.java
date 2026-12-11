package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ik4 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final Iterator f7279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tz0 f7280b;

    public ik4(tz0 tz0Var) {
        this.f7280b = tz0Var;
        this.f7279a = ((qw3) tz0Var.f16630b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7279a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f7280b.f16631c.invoke(this.f7279a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
