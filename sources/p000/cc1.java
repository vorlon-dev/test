package p000;

import com.music.innertube.models.response.GetSearchSuggestionsResponse$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class cc1 {
    public static final GetSearchSuggestionsResponse$Content$Companion Companion = new GetSearchSuggestionsResponse$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final dv3 f2167a;

    public /* synthetic */ cc1(int i, dv3 dv3Var) {
        if (1 == (i & 1)) {
            this.f2167a = dv3Var;
        } else {
            u30.m10260U(i, 1, bc1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cc1) && nz1.m7903b(this.f2167a, ((cc1) obj).f2167a);
    }

    public final int hashCode() {
        return this.f2167a.f3928a.hashCode();
    }

    public final String toString() {
        return "Content(searchSuggestionsSectionRenderer=" + this.f2167a + ")";
    }
}
