package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: v1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2899v1 implements tn2 {

    /* JADX INFO: renamed from: a */
    public transient Collection f17403a;

    /* JADX INFO: renamed from: b */
    public transient Set f17404b;

    /* JADX INFO: renamed from: c */
    public transient Collection f17405c;

    /* JADX INFO: renamed from: d */
    public transient Map f17406d;

    @Override // p000.tn2
    /* JADX INFO: renamed from: a */
    public Map mo6904a() {
        Map map = this.f17406d;
        if (map != null) {
            return map;
        }
        Map mapMo3504c = mo3504c();
        this.f17406d = mapMo3504c;
        return mapMo3504c;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo6906b(Object obj) {
        Iterator it = mo6904a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public abstract Map mo3504c();

    /* JADX INFO: renamed from: d */
    public abstract Collection mo3505d();

    /* JADX INFO: renamed from: e */
    public abstract Set mo3506e();

    @Override // p000.tn2
    public Collection entries() {
        Collection collection = this.f17403a;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo3505d = mo3505d();
        this.f17403a = collectionMo3505d;
        return collectionMo3505d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tn2) {
            return mo6904a().equals(((tn2) obj).mo6904a());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract Collection mo3507f();

    /* JADX INFO: renamed from: g */
    public abstract Iterator mo3508g();

    /* JADX INFO: renamed from: h */
    public final void m10553h(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        get(str).addAll(arrayList);
    }

    public final int hashCode() {
        return mo6904a().hashCode();
    }

    @Override // p000.tn2
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // p000.tn2
    public Set keySet() {
        Set set = this.f17404b;
        if (set != null) {
            return set;
        }
        Set setMo3506e = mo3506e();
        this.f17404b = setMo3506e;
        return setMo3506e;
    }

    @Override // p000.tn2
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) mo6904a().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return mo6904a().toString();
    }

    @Override // p000.tn2
    public Collection values() {
        Collection collection = this.f17405c;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo3507f = mo3507f();
        this.f17405c = collectionMo3507f;
        return collectionMo3507f;
    }
}
