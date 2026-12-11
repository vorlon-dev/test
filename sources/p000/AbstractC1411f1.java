package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: f1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1411f1 extends AbstractC2899v1 implements h82, Serializable {

    /* JADX INFO: renamed from: e */
    public final transient Map f4724e;

    /* JADX INFO: renamed from: f */
    public transient int f4725f;

    public AbstractC1411f1(Map map) {
        jd1.m6441n(map.isEmpty());
        this.f4724e = map;
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: c */
    public Map mo3504c() {
        return new C2349j1(this, this.f4724e);
    }

    @Override // p000.tn2
    public final void clear() {
        Map map = this.f4724e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f4725f = 0;
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: d */
    public final Collection mo3505d() {
        return new C2857u1(this, 0);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: e */
    public Set mo3506e() {
        return new C2397k1(this, this.f4724e);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: f */
    public final Collection mo3507f() {
        return new C2857u1(this, 1);
    }

    @Override // p000.AbstractC2899v1
    /* JADX INFO: renamed from: g */
    public final Iterator mo3508g() {
        return new C1462g1(this, 1);
    }

    @Override // p000.tn2
    public final List get(Object obj) {
        Collection collectionMo3509i = (Collection) this.f4724e.get(obj);
        if (collectionMo3509i == null) {
            collectionMo3509i = mo3509i();
        }
        List list = (List) collectionMo3509i;
        return list instanceof RandomAccess ? new C2546n1(this, obj, list, null) : new C2726r1(this, obj, list, null);
    }

    /* JADX INFO: renamed from: i */
    public abstract Collection mo3509i();

    @Override // p000.tn2
    public final boolean put(Object obj, Object obj2) {
        Map map = this.f4724e;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f4725f++;
            return true;
        }
        Collection collectionMo3509i = mo3509i();
        if (!collectionMo3509i.add(obj2)) {
            C0522cg.m1948h("New Collection violated the Collection spec");
            return false;
        }
        this.f4725f++;
        map.put(obj, collectionMo3509i);
        return true;
    }

    @Override // p000.tn2
    public final int size() {
        return this.f4725f;
    }
}
