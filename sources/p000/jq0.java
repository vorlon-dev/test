package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jq0 extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).m11752z();
        }
        super.clear();
    }

    @Override // java.util.ArrayList
    public final Object clone() {
        jq0 jq0Var = new jq0(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            jq0Var.add(((gq0) it.next()).mo4257i());
        }
        return jq0Var;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        yt2 yt2Var = (yt2) super.remove(iIndexOf);
        yt2Var.m11752z();
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        Iterator<E> it = iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (predicate.test((yt2) it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        for (int i = 0; i < size(); i++) {
            gq0 gq0Var = (gq0) ((yt2) unaryOperator.apply((yt2) get(i)));
            oq4.m8563C(gq0Var);
            yt2 yt2Var = (yt2) super.set(i, gq0Var);
            yt2Var.m11742B(gq0Var);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        Iterator<E> it = iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains((yt2) it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        gq0 gq0Var = (gq0) obj;
        oq4.m8563C(gq0Var);
        yt2 yt2Var = (yt2) super.set(i, gq0Var);
        yt2Var.m11742B(gq0Var);
        return (gq0) yt2Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        Stream map = stream().map(new ib0(4));
        String[] strArr = j74.f8247a;
        return (String) map.collect(Collector.of(new f74("\n"), new g74(), new h74(), new ib0(5), new Collector.Characteristics[0]));
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        yt2 yt2Var = (yt2) super.remove(i);
        yt2Var.m11752z();
        return (gq0) yt2Var;
    }
}
