package p000;

import com.music.innertube.models.TwoColumnBrowseResultsRenderer$SectionListRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gm4 {
    public static final TwoColumnBrowseResultsRenderer$SectionListRenderer$Companion Companion = new TwoColumnBrowseResultsRenderer$SectionListRenderer$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f6026c;

    /* JADX INFO: renamed from: a */
    public final List f6027a;

    /* JADX INFO: renamed from: b */
    public final List f6028b;

    static {
        ep3 ep3Var = new ep3(22);
        i62 i62Var = i62.f6985a;
        f6026c = new w52[]{tx3.m10190r(i62Var, ep3Var), tx3.m10190r(i62Var, new ep3(23))};
    }

    public /* synthetic */ gm4(List list, int i, List list2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, dm4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6027a = list;
        this.f6028b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm4)) {
            return false;
        }
        gm4 gm4Var = (gm4) obj;
        return nz1.m7903b(this.f6027a, gm4Var.f6027a) && nz1.m7903b(this.f6028b, gm4Var.f6028b);
    }

    public final int hashCode() {
        List list = this.f6027a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.f6028b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "SectionListRenderer(contents=" + this.f6027a + ", continuations=" + this.f6028b + ")";
    }
}
