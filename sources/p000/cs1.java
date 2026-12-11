package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs1 extends xr1 implements NavigableSet, Iterable {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f3228f = 0;

    /* JADX INFO: renamed from: d */
    public final transient Comparator f3229d;

    /* JADX INFO: renamed from: e */
    public transient cs1 f3230e;

    public cs1(Comparator comparator) {
        this.f3229d = comparator;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f3229d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        cs1 cn3Var = this.f3230e;
        if (cn3Var == null) {
            cn3 cn3Var2 = (cn3) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(cn3Var2.f3229d);
            if (cn3Var2.isEmpty()) {
                cn3Var = rr2.f14961b != comparatorReverseOrder ? new cn3(um3.f17079e, comparatorReverseOrder) : cn3.f2363w;
            } else {
                cn3Var = new cn3(cn3Var2.f2364v.mo4270s(), comparatorReverseOrder);
            }
            this.f3230e = cn3Var;
            cn3Var.f3230e = this;
        }
        return cn3Var;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        cn3 cn3Var = (cn3) this;
        return cn3Var.m2019m(0, cn3Var.m2020n(obj, z));
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final cn3 subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        jd1.m6441n(this.f3229d.compare(obj, obj2) <= 0);
        cn3 cn3Var = (cn3) this;
        cn3 cn3VarM2019m = cn3Var.m2019m(cn3Var.m2021o(obj, z), cn3Var.f2364v.size());
        return cn3VarM2019m.m2019m(0, cn3VarM2019m.m2020n(obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        cn3 cn3Var = (cn3) this;
        return cn3Var.m2019m(cn3Var.m2021o(obj, true), cn3Var.f2364v.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        cn3 cn3Var = (cn3) this;
        return cn3Var.m2019m(0, cn3Var.m2020n(obj, false));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        cn3 cn3Var = (cn3) this;
        return cn3Var.m2019m(cn3Var.m2021o(obj, z), cn3Var.f2364v.size());
    }
}
