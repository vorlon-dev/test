package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c93 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f2126a;

    /* JADX INFO: renamed from: b */
    public final Object f2127b;

    public c93(Object obj, Object obj2) {
        this.f2126a = obj;
        this.f2127b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c93)) {
            return false;
        }
        c93 c93Var = (c93) obj;
        return nz1.m7903b(this.f2126a, c93Var.f2126a) && nz1.m7903b(this.f2127b, c93Var.f2127b);
    }

    public final int hashCode() {
        Object obj = this.f2126a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f2127b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f2126a + ", " + this.f2127b + ')';
    }
}
