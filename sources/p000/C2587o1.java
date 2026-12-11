package p000;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: o1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2587o1 extends C2349j1 implements SortedMap {

    /* JADX INFO: renamed from: e */
    public SortedSet f11529e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ vn2 f11530f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2587o1(vn2 vn2Var, SortedMap sortedMap) {
        super(vn2Var, sortedMap);
        this.f11530f = vn2Var;
    }

    /* JADX INFO: renamed from: b */
    public SortedSet mo7019b() {
        return new C2637p1(this.f11530f, mo7021d());
    }

    @Override // p000.C2349j1, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f11529e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetMo7019b = mo7019b();
        this.f11529e = sortedSetMo7019b;
        return sortedSetMo7019b;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return mo7021d().comparator();
    }

    /* JADX INFO: renamed from: d */
    public SortedMap mo7021d() {
        return (SortedMap) this.f8101c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return mo7021d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C2587o1(this.f11530f, mo7021d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return mo7021d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C2587o1(this.f11530f, mo7021d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C2587o1(this.f11530f, mo7021d().tailMap(obj));
    }
}
