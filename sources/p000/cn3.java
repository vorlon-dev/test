package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cn3 extends cs1 {

    /* JADX INFO: renamed from: w */
    public static final cn3 f2363w;

    /* JADX INFO: renamed from: v */
    public final transient ir1 f2364v;

    static {
        fr1 fr1Var = ir1.f7484b;
        f2363w = new cn3(um3.f17079e, rr2.f14961b);
    }

    public cn3(ir1 ir1Var, Comparator comparator) {
        super(comparator);
        this.f2364v = ir1Var;
    }

    @Override // p000.xr1, p000.br1
    /* JADX INFO: renamed from: a */
    public final ir1 mo1612a() {
        return this.f2364v;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        return this.f2364v.mo1579b(i, objArr);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: c */
    public final Object[] mo1580c() {
        return this.f2364v.mo1580c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iM2021o = m2021o(obj, true);
        ir1 ir1Var = this.f2364v;
        if (iM2021o == ir1Var.size()) {
            return null;
        }
        return ir1Var.get(iM2021o);
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f2364v, obj, this.f3229d) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof vr1) {
            collection = ((an3) ((vr1) collection)).mo426h();
        }
        Comparator comparator = this.f3229d;
        if (!rl5.m9597q(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        mo4 it = iterator();
        Iterator it2 = collection.iterator();
        AbstractC2983x0 abstractC2983x0 = (AbstractC2983x0) it;
        if (!abstractC2983x0.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = abstractC2983x0.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!abstractC2983x0.hasNext()) {
                        return false;
                    }
                    next2 = abstractC2983x0.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: d */
    public final int mo1581d() {
        return this.f2364v.mo1581d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f2364v.mo4270s().listIterator(0);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: e */
    public final int mo1582e() {
        return this.f2364v.mo1582e();
    }

    @Override // p000.xr1, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f2364v.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f3229d;
        if (!rl5.m9597q(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            mo4 it2 = iterator();
            do {
                AbstractC2983x0 abstractC2983x0 = (AbstractC2983x0) it2;
                if (!abstractC2983x0.hasNext()) {
                    return true;
                }
                next = abstractC2983x0.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return this.f2364v.mo425f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.f2364v.get(0);
        }
        qg1.m9207o();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iM2020n = m2020n(obj, true) - 1;
        if (iM2020n == -1) {
            return null;
        }
        return this.f2364v.get(iM2020n);
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return this.f2364v.listIterator(0);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iM2021o = m2021o(obj, false);
        ir1 ir1Var = this.f2364v;
        if (iM2021o == ir1Var.size()) {
            return null;
        }
        return ir1Var.get(iM2021o);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            qg1.m9207o();
            return null;
        }
        ir1 ir1Var = this.f2364v;
        return ir1Var.get(ir1Var.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iM2020n = m2020n(obj, false) - 1;
        if (iM2020n == -1) {
            return null;
        }
        return this.f2364v.get(iM2020n);
    }

    /* JADX INFO: renamed from: m */
    public final cn3 m2019m(int i, int i2) {
        ir1 ir1Var = this.f2364v;
        if (i == 0 && i2 == ir1Var.size()) {
            return this;
        }
        Comparator comparator = this.f3229d;
        if (i < i2) {
            return new cn3(ir1Var.subList(i, i2), comparator);
        }
        return rr2.f14961b != comparator ? new cn3(um3.f17079e, comparator) : f2363w;
    }

    /* JADX INFO: renamed from: n */
    public final int m2020n(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f2364v, obj, this.f3229d);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: o */
    public final int m2021o(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f2364v, obj, this.f3229d);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2364v.size();
    }
}
