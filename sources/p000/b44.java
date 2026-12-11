package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b44 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f1306a;

    /* JADX INFO: renamed from: b */
    public Object f1307b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ a44 f1308c;

    public b44(a44 a44Var, Comparable comparable, Object obj) {
        this.f1308c = a44Var;
        this.f1306a = comparable;
        this.f1307b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f1306a.compareTo(((b44) obj).f1306a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f1306a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f1307b;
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
    public final Object getKey() {
        return this.f1306a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f1307b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f1306a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f1307b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f1308c.m163b();
        Object obj2 = this.f1307b;
        this.f1307b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f1306a + "=" + this.f1307b;
    }
}
