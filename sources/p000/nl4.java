package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nl4 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f11262a;

    /* JADX INFO: renamed from: b */
    public final Object f11263b;

    /* JADX INFO: renamed from: c */
    public final Object f11264c;

    public nl4(Object obj, Object obj2, Object obj3) {
        this.f11262a = obj;
        this.f11263b = obj2;
        this.f11264c = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nl4)) {
            return false;
        }
        nl4 nl4Var = (nl4) obj;
        return nz1.m7903b(this.f11262a, nl4Var.f11262a) && nz1.m7903b(this.f11263b, nl4Var.f11263b) && nz1.m7903b(this.f11264c, nl4Var.f11264c);
    }

    public final int hashCode() {
        Object obj = this.f11262a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f11263b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f11264c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f11262a + ", " + this.f11263b + ", " + this.f11264c + ')';
    }
}
