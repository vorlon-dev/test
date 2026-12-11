package p000;

import com.music.innertube.models.response.SearchResponse$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wu3 {
    public static final SearchResponse$Companion Companion = new SearchResponse$Companion();

    /* JADX INFO: renamed from: a */
    public final pu3 f18556a;

    /* JADX INFO: renamed from: b */
    public final vu3 f18557b;

    public /* synthetic */ wu3(int i, pu3 pu3Var, vu3 vu3Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, nu3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f18556a = pu3Var;
        this.f18557b = vu3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu3)) {
            return false;
        }
        wu3 wu3Var = (wu3) obj;
        return nz1.m7903b(this.f18556a, wu3Var.f18556a) && nz1.m7903b(this.f18557b, wu3Var.f18557b);
    }

    public final int hashCode() {
        pu3 pu3Var = this.f18556a;
        int iHashCode = (pu3Var == null ? 0 : pu3Var.hashCode()) * 31;
        vu3 vu3Var = this.f18557b;
        return iHashCode + (vu3Var != null ? vu3Var.f17872a.hashCode() : 0);
    }

    public final String toString() {
        return "SearchResponse(contents=" + this.f18556a + ", continuationContents=" + this.f18557b + ")";
    }
}
