package p000;

import com.music.innertube.models.response.FeedbackResponse$Status$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xx0 {
    public static final FeedbackResponse$Status$Companion Companion = new FeedbackResponse$Status$Companion();

    /* JADX INFO: renamed from: a */
    public final boolean f19258a;

    public /* synthetic */ xx0(int i, boolean z) {
        if (1 == (i & 1)) {
            this.f19258a = z;
        } else {
            u30.m10260U(i, 1, wx0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xx0) && this.f19258a == ((xx0) obj).f19258a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19258a);
    }

    public final String toString() {
        return "Status(isProcessed=" + this.f19258a + ")";
    }
}
