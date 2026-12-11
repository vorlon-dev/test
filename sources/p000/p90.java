package p000;

import com.music.innertube.models.response.ContinuationResponse$ContinuationItems$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class p90 {
    public static final ContinuationResponse$ContinuationItems$Companion Companion = new ContinuationResponse$ContinuationItems$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f13259b = {tx3.m10190r(i62.f6985a, new C2686q2(29))};

    /* JADX INFO: renamed from: a */
    public final List f13260a;

    public /* synthetic */ p90(int i, List list) {
        if (1 == (i & 1)) {
            this.f13260a = list;
        } else {
            u30.m10260U(i, 1, o90.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p90) && nz1.m7903b(this.f13260a, ((p90) obj).f13260a);
    }

    public final int hashCode() {
        List list = this.f13260a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("ContinuationItems(continuationItems=", ")", this.f13260a);
    }
}
