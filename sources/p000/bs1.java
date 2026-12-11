package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bs1 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final yr1 f1709a;

    public bs1(Comparator comparator, List list) {
        yr1 yr1VarM1680c;
        Map map = Collections.EMPTY_MAP;
        if (list.size() < 25) {
            Collections.sort(list, comparator);
            int size = list.size();
            Object[] objArr = new Object[size];
            Object[] objArr2 = new Object[size];
            int i = 0;
            for (Object obj : list) {
                objArr[i] = obj;
                objArr2[i] = map.get(obj);
                i++;
            }
            yr1VarM1680c = new C2411ke(comparator, objArr, objArr2);
        } else {
            yr1VarM1680c = by3.m1680c(list, map, comparator);
        }
        this.f1709a = yr1VarM1680c;
    }

    /* JADX INFO: renamed from: a */
    public final bs1 m1624a(Object obj) {
        return new bs1(this.f1709a.mo6534h(obj, null));
    }

    /* JADX INFO: renamed from: b */
    public final as1 m1625b(Object obj) {
        return new as1(this.f1709a.mo6535i(obj));
    }

    /* JADX INFO: renamed from: c */
    public final bs1 m1626c(Object obj) {
        yr1 yr1Var = this.f1709a;
        yr1 yr1VarMo6536j = yr1Var.mo6536j(obj);
        return yr1VarMo6536j == yr1Var ? this : new bs1(yr1VarMo6536j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bs1) {
            return this.f1709a.equals(((bs1) obj).f1709a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1709a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new as1(this.f1709a.iterator());
    }

    public bs1(yr1 yr1Var) {
        this.f1709a = yr1Var;
    }
}
