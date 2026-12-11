package p000;

import com.music.innertube.models.response.FeedbackResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class yx0 {
    public static final FeedbackResponse$Companion Companion = new FeedbackResponse$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f20103b = {tx3.m10190r(i62.f6985a, new v90(13))};

    /* JADX INFO: renamed from: a */
    public final List f20104a;

    public /* synthetic */ yx0(int i, List list) {
        if (1 == (i & 1)) {
            this.f20104a = list;
        } else {
            u30.m10260U(i, 1, vx0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yx0) && nz1.m7903b(this.f20104a, ((yx0) obj).f20104a);
    }

    public final int hashCode() {
        return this.f20104a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("FeedbackResponse(feedbackResponses=", ")", this.f20104a);
    }
}
