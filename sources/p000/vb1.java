package p000;

import com.music.innertube.models.response.GetQueueResponse$QueueData$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class vb1 {
    public static final GetQueueResponse$QueueData$Companion Companion = new GetQueueResponse$QueueData$Companion();

    /* JADX INFO: renamed from: a */
    public final td3 f17573a;

    public /* synthetic */ vb1(int i, td3 td3Var) {
        if (1 == (i & 1)) {
            this.f17573a = td3Var;
        } else {
            u30.m10260U(i, 1, ub1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vb1) && nz1.m7903b(this.f17573a, ((vb1) obj).f17573a);
    }

    public final int hashCode() {
        return this.f17573a.hashCode();
    }

    public final String toString() {
        return "QueueData(content=" + this.f17573a + ")";
    }
}
