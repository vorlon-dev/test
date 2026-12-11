package p000;

import com.music.innertube.models.comment.ContinuationItemRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class k90 {
    public static final ContinuationItemRenderer$Companion Companion = new ContinuationItemRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final String f9023a;

    /* JADX INFO: renamed from: b */
    public final i90 f9024b;

    /* JADX INFO: renamed from: c */
    public final C2672pt f9025c;

    public /* synthetic */ k90(int i, String str, i90 i90Var, C2672pt c2672pt) {
        if ((i & 1) == 0) {
            this.f9023a = null;
        } else {
            this.f9023a = str;
        }
        if ((i & 2) == 0) {
            this.f9024b = null;
        } else {
            this.f9024b = i90Var;
        }
        if ((i & 4) == 0) {
            this.f9025c = null;
        } else {
            this.f9025c = c2672pt;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k90)) {
            return false;
        }
        k90 k90Var = (k90) obj;
        return nz1.m7903b(this.f9023a, k90Var.f9023a) && nz1.m7903b(this.f9024b, k90Var.f9024b) && nz1.m7903b(this.f9025c, k90Var.f9025c);
    }

    public final int hashCode() {
        String str = this.f9023a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        i90 i90Var = this.f9024b;
        int iHashCode2 = (iHashCode + (i90Var == null ? 0 : i90Var.hashCode())) * 31;
        C2672pt c2672pt = this.f9025c;
        return iHashCode2 + (c2672pt != null ? c2672pt.f13659a.hashCode() : 0);
    }

    public final String toString() {
        return "ContinuationItemRenderer(trigger=" + this.f9023a + ", continuationEndpoint=" + this.f9024b + ", button=" + this.f9025c + ")";
    }
}
