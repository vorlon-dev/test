package p000;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ac5 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public Object[] f196a;

    /* JADX INFO: renamed from: b */
    public int f197b;

    /* JADX INFO: renamed from: c */
    public Map f198c;

    /* JADX INFO: renamed from: d */
    public boolean f199d;

    /* JADX INFO: renamed from: e */
    public volatile C0474be f200e;

    /* JADX INFO: renamed from: f */
    public Map f201f;

    public ac5() {
        Map map = Collections.EMPTY_MAP;
        this.f198c = map;
        this.f201f = map;
    }

    /* JADX INFO: renamed from: a */
    public final bc5 m317a(int i) {
        if (i < this.f197b) {
            return (bc5) this.f196a[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    /* JADX INFO: renamed from: b */
    public final Set m318b() {
        return this.f198c.isEmpty() ? Collections.EMPTY_SET : this.f198c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m322f();
        int iM321e = m321e(comparable);
        if (iM321e >= 0) {
            return ((bc5) this.f196a[iM321e]).setValue(obj);
        }
        m322f();
        if (this.f196a == null) {
            this.f196a = new Object[16];
        }
        int i = -(iM321e + 1);
        if (i >= 16) {
            return m323g().put(comparable, obj);
        }
        if (this.f197b == 16) {
            bc5 bc5Var = (bc5) this.f196a[15];
            this.f197b = 15;
            m323g().put(bc5Var.f1442a, bc5Var.f1443b);
        }
        Object[] objArr = this.f196a;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.f196a[i] = new bc5(this, comparable, obj);
        this.f197b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m322f();
        if (this.f197b != 0) {
            this.f196a = null;
            this.f197b = 0;
        }
        if (this.f198c.isEmpty()) {
            return;
        }
        this.f198c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m321e(comparable) >= 0 || this.f198c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Object m320d(int i) {
        m322f();
        Object[] objArr = this.f196a;
        Object obj = ((bc5) objArr[i]).f1443b;
        System.arraycopy(objArr, i + 1, objArr, i, (this.f197b - i) - 1);
        this.f197b--;
        if (!this.f198c.isEmpty()) {
            Iterator it = m323g().entrySet().iterator();
            Object[] objArr2 = this.f196a;
            int i2 = this.f197b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new bc5(this, (Comparable) entry.getKey(), entry.getValue());
            this.f197b++;
            it.remove();
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public final int m321e(Comparable comparable) {
        int i = this.f197b;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((bc5) this.f196a[i2]).f1442a);
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((bc5) this.f196a[i4]).f1442a);
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f200e == null) {
            this.f200e = new C0474be(this, 2);
        }
        return this.f200e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac5)) {
            return super.equals(obj);
        }
        ac5 ac5Var = (ac5) obj;
        int size = size();
        if (size == ac5Var.size()) {
            int i = this.f197b;
            if (i != ac5Var.f197b) {
                return entrySet().equals(ac5Var.entrySet());
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (m317a(i2).equals(ac5Var.m317a(i2))) {
                }
            }
            if (i != size) {
                return this.f198c.equals(ac5Var.f198c);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m322f() {
        if (this.f199d) {
            qg1.m9196d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final SortedMap m323g() {
        m322f();
        if (this.f198c.isEmpty() && !(this.f198c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f198c = treeMap;
            this.f201f = treeMap.descendingMap();
        }
        return (SortedMap) this.f198c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM321e = m321e(comparable);
        return iM321e >= 0 ? ((bc5) this.f196a[iM321e]).f1443b : this.f198c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.f197b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f196a[i2].hashCode();
        }
        return this.f198c.size() > 0 ? this.f198c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m322f();
        Comparable comparable = (Comparable) obj;
        int iM321e = m321e(comparable);
        if (iM321e >= 0) {
            return m320d(iM321e);
        }
        if (this.f198c.isEmpty()) {
            return null;
        }
        return this.f198c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f198c.size() + this.f197b;
    }
}
