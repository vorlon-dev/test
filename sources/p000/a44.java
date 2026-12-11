package p000;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a44 extends AbstractMap {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f76f = 0;

    /* JADX INFO: renamed from: a */
    public List f77a;

    /* JADX INFO: renamed from: b */
    public Map f78b;

    /* JADX INFO: renamed from: c */
    public boolean f79c;

    /* JADX INFO: renamed from: d */
    public volatile C0474be f80d;

    /* JADX INFO: renamed from: e */
    public Map f81e;

    /* JADX INFO: renamed from: f */
    public static a44 m161f() {
        a44 a44Var = new a44();
        a44Var.f77a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        a44Var.f78b = map;
        a44Var.f81e = map;
        return a44Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m162a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.f77a.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((b44) this.f77a.get(i3)).f1306a);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((b44) this.f77a.get(i4)).f1306a);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((b44) this.f77a.get(i3)).f1306a);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m163b() {
        if (this.f79c) {
            qg1.m9196d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m164c(int i) {
        return (Map.Entry) this.f77a.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m163b();
        if (!this.f77a.isEmpty()) {
            this.f77a.clear();
        }
        if (this.f78b.isEmpty()) {
            return;
        }
        this.f78b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m162a(comparable) >= 0 || this.f78b.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Set m165d() {
        return this.f78b.isEmpty() ? Collections.EMPTY_SET : this.f78b.entrySet();
    }

    /* JADX INFO: renamed from: e */
    public final SortedMap m166e() {
        m163b();
        if (this.f78b.isEmpty() && !(this.f78b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f78b = treeMap;
            this.f81e = treeMap.descendingMap();
        }
        return (SortedMap) this.f78b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f80d == null) {
            this.f80d = new C0474be(this, 1);
        }
        return this.f80d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a44)) {
            return super.equals(obj);
        }
        a44 a44Var = (a44) obj;
        int size = size();
        if (size == a44Var.size()) {
            int size2 = this.f77a.size();
            if (size2 != a44Var.f77a.size()) {
                return ((AbstractSet) entrySet()).equals(a44Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (m164c(i).equals(a44Var.m164c(i))) {
                }
            }
            if (size2 != size) {
                return this.f78b.equals(a44Var.f78b);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m163b();
        int iM162a = m162a(comparable);
        if (iM162a >= 0) {
            return ((b44) this.f77a.get(iM162a)).setValue(obj);
        }
        m163b();
        if (this.f77a.isEmpty() && !(this.f77a instanceof ArrayList)) {
            this.f77a = new ArrayList(16);
        }
        int i = -(iM162a + 1);
        if (i >= 16) {
            return m166e().put(comparable, obj);
        }
        if (this.f77a.size() == 16) {
            b44 b44Var = (b44) this.f77a.remove(15);
            m166e().put(b44Var.f1306a, b44Var.f1307b);
        }
        this.f77a.add(i, new b44(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM162a = m162a(comparable);
        return iM162a >= 0 ? ((b44) this.f77a.get(iM162a)).f1307b : this.f78b.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public final Object m168h(int i) {
        m163b();
        Object obj = ((b44) this.f77a.remove(i)).f1307b;
        if (!this.f78b.isEmpty()) {
            Iterator it = m166e().entrySet().iterator();
            List list = this.f77a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new b44(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f77a.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((b44) this.f77a.get(i)).hashCode();
        }
        return this.f78b.size() > 0 ? this.f78b.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m163b();
        Comparable comparable = (Comparable) obj;
        int iM162a = m162a(comparable);
        if (iM162a >= 0) {
            return m168h(iM162a);
        }
        if (this.f78b.isEmpty()) {
            return null;
        }
        return this.f78b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f78b.size() + this.f77a.size();
    }
}
