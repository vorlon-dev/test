package p000;

import com.music.innertube.models.response.ContinuationResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class s90 {
    public static final ContinuationResponse$Companion Companion = new ContinuationResponse$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f15252b = {tx3.m10190r(i62.f6985a, new C2686q2(28))};

    /* JADX INFO: renamed from: a */
    public final List f15253a;

    public /* synthetic */ s90(int i, List list) {
        if (1 == (i & 1)) {
            this.f15253a = list;
        } else {
            u30.m10260U(i, 1, n90.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s90) && nz1.m7903b(this.f15253a, ((s90) obj).f15253a);
    }

    public final int hashCode() {
        List list = this.f15253a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("ContinuationResponse(onResponseReceivedActions=", ")", this.f15253a);
    }
}
