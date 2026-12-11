package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: l1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2444l1 extends C2587o1 implements NavigableMap {

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ vn2 f9589v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2444l1(vn2 vn2Var, NavigableMap navigableMap) {
        super(vn2Var, navigableMap);
        this.f9589v = vn2Var;
    }

    @Override // p000.C2587o1
    /* JADX INFO: renamed from: b */
    public final SortedSet mo7019b() {
        return new C2504m1(this.f9589v, mo7021d());
    }

    @Override // p000.C2587o1
    /* JADX INFO: renamed from: c */
    public final SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry entryCeilingEntry = mo7021d().ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return m6214a(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return mo7021d().ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new C2444l1(this.f9589v, mo7021d().descendingMap());
    }

    /* JADX INFO: renamed from: e */
    public final cr1 m7022e(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        Collection collectionMo3509i = this.f9589v.mo3509i();
        collectionMo3509i.addAll((Collection) entry.getValue());
        it.remove();
        return new cr1(entry.getKey(), Collections.unmodifiableList((List) collectionMo3509i));
    }

    @Override // p000.C2587o1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final NavigableMap mo7021d() {
        return (NavigableMap) ((SortedMap) this.f8101c);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry entryFirstEntry = mo7021d().firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return m6214a(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry entryFloorEntry = mo7021d().floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return m6214a(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return mo7021d().floorKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return new C2444l1(this.f9589v, mo7021d().headMap(obj, z));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry entryHigherEntry = mo7021d().higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return m6214a(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return mo7021d().higherKey(obj);
    }

    @Override // p000.C2587o1, p000.C2349j1, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry entryLastEntry = mo7021d().lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return m6214a(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry entryLowerEntry = mo7021d().lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return m6214a(entryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return mo7021d().lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return m7022e(((C1504h1) entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return m7022e(((C1504h1) ((C2349j1) descendingMap()).entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new C2444l1(this.f9589v, mo7021d().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return new C2444l1(this.f9589v, mo7021d().tailMap(obj, z));
    }

    @Override // p000.C2587o1, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // p000.C2587o1, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // p000.C2587o1, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
