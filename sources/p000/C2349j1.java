package p000;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: j1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2349j1 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public transient C1504h1 f8099a;

    /* JADX INFO: renamed from: b */
    public transient C2857u1 f8100b;

    /* JADX INFO: renamed from: c */
    public final transient Map f8101c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC1411f1 f8102d;

    public C2349j1(AbstractC1411f1 abstractC1411f1, Map map) {
        this.f8102d = abstractC1411f1;
        this.f8101c = map;
    }

    /* JADX INFO: renamed from: a */
    public final cr1 m6214a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        AbstractC1411f1 abstractC1411f1 = this.f8102d;
        return new cr1(key, z ? new C2546n1(abstractC1411f1, key, list, null) : new C2726r1(abstractC1411f1, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        AbstractC1411f1 abstractC1411f1 = this.f8102d;
        if (this.f8101c == abstractC1411f1.f4724e) {
            abstractC1411f1.clear();
        } else {
            w95.m10936c(new C1553i1(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f8101c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C1504h1 c1504h1 = this.f8099a;
        if (c1504h1 != null) {
            return c1504h1;
        }
        C1504h1 c1504h2 = new C1504h1(this, 0);
        this.f8099a = c1504h2;
        return c1504h2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f8101c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f8101c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        AbstractC1411f1 abstractC1411f1 = this.f8102d;
        return z ? new C2546n1(abstractC1411f1, obj, list, null) : new C2726r1(abstractC1411f1, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f8101c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f8102d.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f8101c.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractC1411f1 abstractC1411f1 = this.f8102d;
        Collection collectionMo3509i = abstractC1411f1.mo3509i();
        collectionMo3509i.addAll(collection);
        abstractC1411f1.f4725f -= collection.size();
        collection.clear();
        return collectionMo3509i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f8101c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f8101c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C2857u1 c2857u1 = this.f8100b;
        if (c2857u1 != null) {
            return c2857u1;
        }
        C2857u1 c2857u2 = new C2857u1(this);
        this.f8100b = c2857u2;
        return c2857u2;
    }
}
