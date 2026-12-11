package p000;

import com.music.innertube.models.SearchSuggestionsSectionRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class cv3 {
    public static final SearchSuggestionsSectionRenderer$Content$Companion Companion = new SearchSuggestionsSectionRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final bv3 f3270a;

    /* JADX INFO: renamed from: b */
    public final oq2 f3271b;

    public /* synthetic */ cv3(int i, bv3 bv3Var, oq2 oq2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, zu3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3270a = bv3Var;
        this.f3271b = oq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv3)) {
            return false;
        }
        cv3 cv3Var = (cv3) obj;
        return nz1.m7903b(this.f3270a, cv3Var.f3270a) && nz1.m7903b(this.f3271b, cv3Var.f3271b);
    }

    public final int hashCode() {
        bv3 bv3Var = this.f3270a;
        int iHashCode = (bv3Var == null ? 0 : bv3Var.hashCode()) * 31;
        oq2 oq2Var = this.f3271b;
        return iHashCode + (oq2Var != null ? oq2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(searchSuggestionRenderer=" + this.f3270a + ", musicResponsiveListItemRenderer=" + this.f3271b + ")";
    }
}
