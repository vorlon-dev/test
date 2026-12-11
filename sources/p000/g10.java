package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g10 extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final Collection f5496a;

    /* JADX INFO: renamed from: b */
    public final eh2 f5497b;

    public g10(Collection collection, eh2 eh2Var) {
        collection.getClass();
        this.f5496a = collection;
        this.f5497b = eh2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f5496a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f5496a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f5496a.iterator();
        eh2 eh2Var = this.f5497b;
        eh2Var.getClass();
        return new o02(it, eh2Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f5496a.size();
    }
}
