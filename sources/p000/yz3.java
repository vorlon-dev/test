package p000;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yz3 extends xz3 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f19293a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f19293a.iterator();
        it.getClass();
        je3 je3Var = this.f19294b;
        je3Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (je3Var.apply(next)) {
                return next;
            }
        }
        qg1.m9207o();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new yz3(((SortedSet) this.f19293a).headSet(obj), this.f19294b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f19293a;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f19294b.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new yz3(((SortedSet) this.f19293a).subSet(obj, obj2), this.f19294b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new yz3(((SortedSet) this.f19293a).tailSet(obj), this.f19294b);
    }
}
