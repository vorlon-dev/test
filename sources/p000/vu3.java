package p000;

import com.music.innertube.models.response.SearchResponse$ContinuationContents$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class vu3 {
    public static final SearchResponse$ContinuationContents$Companion Companion = new SearchResponse$ContinuationContents$Companion();

    /* JADX INFO: renamed from: a */
    public final uu3 f17872a;

    public /* synthetic */ vu3(int i, uu3 uu3Var) {
        if (1 == (i & 1)) {
            this.f17872a = uu3Var;
        } else {
            u30.m10260U(i, 1, qu3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vu3) && nz1.m7903b(this.f17872a, ((vu3) obj).f17872a);
    }

    public final int hashCode() {
        return this.f17872a.hashCode();
    }

    public final String toString() {
        return "ContinuationContents(musicShelfContinuation=" + this.f17872a + ")";
    }
}
