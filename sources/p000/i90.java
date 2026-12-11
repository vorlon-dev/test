package p000;

import com.music.innertube.models.comment.ContinuationItemRenderer$ContinuationEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class i90 {
    public static final ContinuationItemRenderer$ContinuationEndpoint$Companion Companion = new ContinuationItemRenderer$ContinuationEndpoint$Companion();

    /* JADX INFO: renamed from: a */
    public final String f7056a;

    /* JADX INFO: renamed from: b */
    public final g90 f7057b;

    public /* synthetic */ i90(int i, String str, g90 g90Var) {
        if ((i & 1) == 0) {
            this.f7056a = null;
        } else {
            this.f7056a = str;
        }
        if ((i & 2) == 0) {
            this.f7057b = null;
        } else {
            this.f7057b = g90Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i90)) {
            return false;
        }
        i90 i90Var = (i90) obj;
        return nz1.m7903b(this.f7056a, i90Var.f7056a) && nz1.m7903b(this.f7057b, i90Var.f7057b);
    }

    public final int hashCode() {
        String str = this.f7056a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        g90 g90Var = this.f7057b;
        return iHashCode + (g90Var != null ? g90Var.hashCode() : 0);
    }

    public final String toString() {
        return "ContinuationEndpoint(clickTrackingParams=" + this.f7056a + ", continuationCommand=" + this.f7057b + ")";
    }
}
