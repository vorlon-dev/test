package p000;

import com.music.innertube.models.response.BrowseResponse$ContinuationContents$GridContinuation$Companion;
import java.util.List;

/* JADX INFO: renamed from: dr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1327dr {
    public static final BrowseResponse$ContinuationContents$GridContinuation$Companion Companion = new BrowseResponse$ContinuationContents$GridContinuation$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f3867c;

    /* JADX INFO: renamed from: a */
    public final List f3868a;

    /* JADX INFO: renamed from: b */
    public final List f3869b;

    static {
        C2686q2 c2686q2 = new C2686q2(8);
        i62 i62Var = i62.f6985a;
        f3867c = new w52[]{tx3.m10190r(i62Var, c2686q2), tx3.m10190r(i62Var, new C2686q2(9))};
    }

    public /* synthetic */ C1327dr(List list, int i, List list2) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C1283cr.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3868a = (i & 1) == 0 ? mr0.f10746a : list;
        this.f3869b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1327dr)) {
            return false;
        }
        C1327dr c1327dr = (C1327dr) obj;
        return nz1.m7903b(this.f3868a, c1327dr.f3868a) && nz1.m7903b(this.f3869b, c1327dr.f3869b);
    }

    public final int hashCode() {
        int iHashCode = this.f3868a.hashCode() * 31;
        List list = this.f3869b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "GridContinuation(items=" + this.f3868a + ", continuations=" + this.f3869b + ")";
    }
}
