package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bc5 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f1442a;

    /* JADX INFO: renamed from: b */
    public Object f1443b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ac5 f1444c;

    public bc5(ac5 ac5Var, Comparable comparable, Object obj) {
        this.f1444c = ac5Var;
        this.f1442a = comparable;
        this.f1443b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f1442a.compareTo(((bc5) obj).f1442a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f1442a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f1443b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f1442a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f1443b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f1442a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f1443b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f1444c.m322f();
        Object obj2 = this.f1443b;
        this.f1443b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f1442a);
        String strValueOf2 = String.valueOf(this.f1443b);
        return n32.m7636l(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length()), strValueOf, "=", strValueOf2);
    }
}
