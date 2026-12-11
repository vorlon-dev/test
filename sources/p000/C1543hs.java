package p000;

import com.music.innertube.models.response.BrowseResponse$ResponseAction$ContinuationItems$Companion;
import java.util.List;

/* JADX INFO: renamed from: hs */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1543hs {
    public static final BrowseResponse$ResponseAction$ContinuationItems$Companion Companion = new BrowseResponse$ResponseAction$ContinuationItems$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f6767b = {tx3.m10190r(i62.f6985a, new C2686q2(16))};

    /* JADX INFO: renamed from: a */
    public final List f6768a;

    public /* synthetic */ C1543hs(int i, List list) {
        if (1 == (i & 1)) {
            this.f6768a = list;
        } else {
            u30.m10260U(i, 1, C1494gs.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1543hs) && nz1.m7903b(this.f6768a, ((C1543hs) obj).f6768a);
    }

    public final int hashCode() {
        List list = this.f6768a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("ContinuationItems(continuationItems=", ")", this.f6768a);
    }
}
