package p000;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vn2 extends AbstractC1411f1 {

    /* JADX INFO: renamed from: v */
    public transient un2 f17773v;

    @Override // p000.AbstractC1411f1, p000.AbstractC2899v1
    /* JADX INFO: renamed from: c */
    public final Map mo3504c() {
        Map map = this.f4724e;
        if (map instanceof NavigableMap) {
            return new C2444l1(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new C2587o1(this, (SortedMap) map) : new C2349j1(this, map);
    }

    @Override // p000.AbstractC1411f1, p000.AbstractC2899v1
    /* JADX INFO: renamed from: e */
    public final Set mo3506e() {
        Map map = this.f4724e;
        if (map instanceof NavigableMap) {
            return new C2504m1(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new C2637p1(this, (SortedMap) map) : new C2397k1(this, map);
    }

    @Override // p000.AbstractC1411f1
    /* JADX INFO: renamed from: i */
    public final Collection mo3509i() {
        return (List) this.f17773v.get();
    }
}
