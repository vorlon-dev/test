package p000;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: p1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2637p1 extends C2397k1 implements SortedSet {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ vn2 f13054c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2637p1(vn2 vn2Var, SortedMap sortedMap) {
        super(vn2Var, sortedMap);
        this.f13054c = vn2Var;
    }

    /* JADX INFO: renamed from: a */
    public SortedMap mo7361a() {
        return (SortedMap) this.f8839a;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return mo7361a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return mo7361a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C2637p1(this.f13054c, mo7361a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return mo7361a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C2637p1(this.f13054c, mo7361a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C2637p1(this.f13054c, mo7361a().tailMap(obj));
    }
}
