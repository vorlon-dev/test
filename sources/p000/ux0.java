package p000;

import com.music.innertube.models.FeedbackEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ux0 extends yr0 {
    public static final FeedbackEndpoint$Companion Companion = new FeedbackEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public final String f17327b;

    public /* synthetic */ ux0(int i, String str) {
        if (1 == (i & 1)) {
            this.f17327b = str;
        } else {
            u30.m10260U(i, 1, tx0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ux0) && nz1.m7903b(this.f17327b, ((ux0) obj).f17327b);
    }

    public final int hashCode() {
        return this.f17327b.hashCode();
    }

    public final String toString() {
        return n32.m7633i("FeedbackEndpoint(feedbackToken=", this.f17327b, ")");
    }
}
