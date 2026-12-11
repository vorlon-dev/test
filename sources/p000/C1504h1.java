package p000;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: h1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1504h1 extends zz3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractMap f6281b;

    public /* synthetic */ C1504h1(AbstractMap abstractMap, int i) {
        this.f6280a = i;
        this.f6281b = abstractMap;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4356a(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Map mapM4357b = m4357b();
        mapM4357b.getClass();
        try {
            obj2 = mapM4357b.get(key);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        if (tx3.m10184l(obj2, entry.getValue())) {
            return obj2 != null || m4357b().containsKey(key);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final Map m4357b() {
        int i = this.f6280a;
        AbstractMap abstractMap = this.f6281b;
        switch (i) {
            case 0:
                return (C2349j1) abstractMap;
            default:
                return (ih2) abstractMap;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4358c(Object obj) {
        if (contains(obj) && (obj instanceof Map.Entry)) {
            return m4357b().keySet().remove(((Map.Entry) obj).getKey());
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        m4357b().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f6280a) {
            case 0:
                Set setEntrySet = ((C2349j1) this.f6281b).f8101c.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return m4356a(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return m4357b().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.f6280a;
        AbstractMap abstractMap = this.f6281b;
        switch (i) {
            case 0:
                return new C1553i1((C2349j1) abstractMap);
            default:
                return ((ih2) abstractMap).m4942b();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        Object objRemove;
        switch (this.f6280a) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1411f1 abstractC1411f1 = ((C2349j1) this.f6281b).f8102d;
                Object key = entry.getKey();
                Map map = abstractC1411f1.f4724e;
                map.getClass();
                try {
                    objRemove = map.remove(key);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    objRemove = null;
                }
                Collection collection = (Collection) objRemove;
                if (collection != null) {
                    int size = collection.size();
                    collection.clear();
                    abstractC1411f1.f4725f -= size;
                }
                return true;
            default:
                return m4358c(obj);
        }
    }

    @Override // p000.zz3, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        try {
            collection.getClass();
            return super.removeAll(collection);
        } catch (UnsupportedOperationException unused) {
            Iterator it = collection.iterator();
            boolean zRemove = false;
            while (it.hasNext()) {
                zRemove |= remove(it.next());
            }
            return zRemove;
        }
    }

    @Override // p000.zz3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        try {
            collection.getClass();
            return super.retainAll(collection);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSet = new HashSet(nz1.m7905d(collection.size()));
            for (Object obj : collection) {
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    hashSet.add(((Map.Entry) obj).getKey());
                }
            }
            return m4357b().keySet().retainAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return m4357b().size();
    }
}
