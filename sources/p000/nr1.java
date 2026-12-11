package p000;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nr1 implements Map, Serializable {

    /* JADX INFO: renamed from: a */
    public transient wm3 f11322a;

    /* JADX INFO: renamed from: b */
    public transient xm3 f11323b;

    /* JADX INFO: renamed from: c */
    public transient ym3 f11324c;

    /* JADX INFO: renamed from: a */
    public static mr1 m7815a() {
        return new mr1(4);
    }

    /* JADX INFO: renamed from: b */
    public static nr1 m7816b(Map map) {
        if ((map instanceof nr1) && !(map instanceof SortedMap)) {
            return (nr1) map;
        }
        Set setEntrySet = map.entrySet();
        mr1 mr1Var = new mr1(setEntrySet != null ? setEntrySet.size() : 4);
        mr1Var.m7547c(setEntrySet);
        return mr1Var.m7545a(true);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final xr1 entrySet() {
        wm3 wm3Var = this.f11322a;
        if (wm3Var != null) {
            return wm3Var;
        }
        zm3 zm3Var = (zm3) this;
        wm3 wm3Var2 = new wm3(zm3Var, zm3Var.f20624e, zm3Var.f20625f);
        this.f11322a = wm3Var2;
        return wm3Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final xr1 keySet() {
        xm3 xm3Var = this.f11323b;
        if (xm3Var != null) {
            return xm3Var;
        }
        zm3 zm3Var = (zm3) this;
        xm3 xm3Var2 = new xm3(zm3Var, new ym3(zm3Var.f20624e, 0, zm3Var.f20625f));
        this.f11323b = xm3Var2;
        return xm3Var2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final br1 values() {
        ym3 ym3Var = this.f11324c;
        if (ym3Var != null) {
            return ym3Var;
        }
        zm3 zm3Var = (zm3) this;
        ym3 ym3Var2 = new ym3(zm3Var.f20624e, 1, zm3Var.f20625f);
        this.f11324c = ym3Var2;
        return ym3Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return nz1.m7917q(this, obj);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return oq4.m8610t(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((zm3) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return nz1.m7897M(this);
    }
}
