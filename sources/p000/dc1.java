package p000;

import com.music.innertube.models.response.GetSearchSuggestionsResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class dc1 {
    public static final GetSearchSuggestionsResponse$Companion Companion = new GetSearchSuggestionsResponse$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f3584b = {tx3.m10190r(i62.f6985a, new cb1(3))};

    /* JADX INFO: renamed from: a */
    public final List f3585a;

    public /* synthetic */ dc1(int i, List list) {
        if (1 == (i & 1)) {
            this.f3585a = list;
        } else {
            u30.m10260U(i, 1, ac1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dc1) && nz1.m7903b(this.f3585a, ((dc1) obj).f3585a);
    }

    public final int hashCode() {
        List list = this.f3585a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("GetSearchSuggestionsResponse(contents=", ")", this.f3585a);
    }
}
