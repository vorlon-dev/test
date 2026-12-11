package p000;

import com.music.innertube.models.response.BrowseResponse$TwoColumnBrowseResultsRenderer$Companion;
import java.util.List;

/* JADX INFO: renamed from: ms */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2536ms {
    public static final BrowseResponse$TwoColumnBrowseResultsRenderer$Companion Companion = new BrowseResponse$TwoColumnBrowseResultsRenderer$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f10760c = {tx3.m10190r(i62.f6985a, new C2686q2(17)), null};

    /* JADX INFO: renamed from: a */
    public final List f10761a;

    /* JADX INFO: renamed from: b */
    public final C2433ks f10762b;

    public /* synthetic */ C2536ms(int i, List list, C2433ks c2433ks) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, C2485ls.INSTANCE.getDescriptor());
            throw null;
        }
        this.f10761a = list;
        this.f10762b = c2433ks;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2536ms)) {
            return false;
        }
        C2536ms c2536ms = (C2536ms) obj;
        return nz1.m7903b(this.f10761a, c2536ms.f10761a) && nz1.m7903b(this.f10762b, c2536ms.f10762b);
    }

    public final int hashCode() {
        List list = this.f10761a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C2433ks c2433ks = this.f10762b;
        return iHashCode + (c2433ks != null ? c2433ks.hashCode() : 0);
    }

    public final String toString() {
        return "TwoColumnBrowseResultsRenderer(tabs=" + this.f10761a + ", secondaryContents=" + this.f10762b + ")";
    }
}
