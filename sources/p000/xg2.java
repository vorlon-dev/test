package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xg2 implements Map.Entry, h42 {

    /* JADX INFO: renamed from: a */
    public final Object f18958a;

    /* JADX INFO: renamed from: b */
    public final Object f18959b;

    public xg2(Object obj, Object obj2) {
        this.f18958a = obj;
        this.f18959b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg2)) {
            return false;
        }
        xg2 xg2Var = (xg2) obj;
        return nz1.m7903b(this.f18958a, xg2Var.f18958a) && nz1.m7903b(this.f18959b, xg2Var.f18959b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f18958a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f18959b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f18958a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f18959b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f18958a + ", value=" + this.f18959b + ')';
    }
}
