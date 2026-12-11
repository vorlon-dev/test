package p000;

import com.music.innertube.models.response.SearchResponse$Contents$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class pu3 {
    public static final SearchResponse$Contents$Companion Companion = new SearchResponse$Contents$Companion();

    /* JADX INFO: renamed from: a */
    public final hc4 f13693a;

    public /* synthetic */ pu3(int i, hc4 hc4Var) {
        if (1 == (i & 1)) {
            this.f13693a = hc4Var;
        } else {
            u30.m10260U(i, 1, ou3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pu3) && nz1.m7903b(this.f13693a, ((pu3) obj).f13693a);
    }

    public final int hashCode() {
        hc4 hc4Var = this.f13693a;
        if (hc4Var == null) {
            return 0;
        }
        return hc4Var.f6501a.hashCode();
    }

    public final String toString() {
        return "Contents(tabbedSearchResultsRenderer=" + this.f13693a + ")";
    }
}
