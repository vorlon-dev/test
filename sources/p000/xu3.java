package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xu3 {

    /* JADX INFO: renamed from: a */
    public final List f19197a;

    /* JADX INFO: renamed from: b */
    public final String f19198b;

    public xu3(List list, String str) {
        this.f19197a = list;
        this.f19198b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xu3)) {
            return false;
        }
        xu3 xu3Var = (xu3) obj;
        return this.f19197a.equals(xu3Var.f19197a) && nz1.m7903b(this.f19198b, xu3Var.f19198b);
    }

    public final int hashCode() {
        int iHashCode = this.f19197a.hashCode() * 31;
        String str = this.f19198b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "SearchResult(items=" + this.f19197a + ", continuation=" + this.f19198b + ")";
    }
}
