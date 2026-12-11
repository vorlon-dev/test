package p000;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: u1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2857u1 extends AbstractCollection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16658a;

    /* JADX INFO: renamed from: b */
    public final Object f16659b;

    public C2857u1(AbstractMap abstractMap) {
        this.f16658a = 3;
        this.f16659b = abstractMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int i = this.f16658a;
        Object obj = this.f16659b;
        switch (i) {
            case 0:
                ((AbstractC2899v1) obj).clear();
                break;
            case 1:
                ((AbstractC1411f1) obj).clear();
                break;
            case 2:
                ((y30) obj).clear();
                break;
            default:
                ((AbstractMap) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        int i = this.f16658a;
        Object obj2 = this.f16659b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                Collection collection = (Collection) ((AbstractC2899v1) obj2).mo6904a().get(key);
                return collection != null && collection.contains(value);
            case 1:
                return ((AbstractC1411f1) obj2).mo6906b(obj);
            case 2:
            default:
                return super.contains(obj);
            case 3:
                return ((AbstractMap) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f16658a) {
            case 3:
                return ((AbstractMap) this.f16659b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.f16658a;
        Object obj = this.f16659b;
        switch (i) {
            case 0:
                return ((AbstractC2899v1) obj).mo3508g();
            case 1:
                return new C1462g1((AbstractC1411f1) obj, 0);
            case 2:
                y30 y30Var = (y30) obj;
                Map mapM11469c = y30Var.m11469c();
                return mapM11469c != null ? mapM11469c.values().iterator() : new v30(y30Var, 2);
            default:
                return new gh2(((AbstractMap) obj).entrySet().iterator(), 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        int i = this.f16658a;
        Object obj2 = this.f16659b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return ((AbstractC2899v1) obj2).remove(entry.getKey(), entry.getValue());
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry2 : abstractMap.entrySet()) {
                        if (tx3.m10184l(obj, entry2.getValue())) {
                            abstractMap.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f16658a) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.f16659b;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f16658a) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.f16659b;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = this.f16658a;
        Object obj = this.f16659b;
        switch (i) {
            case 0:
                return ((AbstractC2899v1) obj).size();
            case 1:
                return ((AbstractC1411f1) obj).f4725f;
            case 2:
                return ((y30) obj).size();
            default:
                return ((AbstractMap) obj).size();
        }
    }

    public /* synthetic */ C2857u1(Object obj, int i) {
        this.f16658a = i;
        this.f16659b = obj;
    }
}
