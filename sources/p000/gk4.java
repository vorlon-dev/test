package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk4 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f5974a;

    public gk4(Iterator it) {
        it.getClass();
        this.f5974a = it;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo1876a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5974a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo1876a(this.f5974a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5974a.remove();
    }
}
