package p000;

import com.music.innertube.models.comment.CommentResponse$FrameworkUpdates$EntityBatchUpdate$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class t20 {
    public static final CommentResponse$FrameworkUpdates$EntityBatchUpdate$Companion Companion = new CommentResponse$FrameworkUpdates$EntityBatchUpdate$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f15806b = {tx3.m10190r(i62.f6985a, new C2686q2(23))};

    /* JADX INFO: renamed from: a */
    public final List f15807a;

    public /* synthetic */ t20(int i, List list) {
        if ((i & 1) == 0) {
            this.f15807a = null;
        } else {
            this.f15807a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t20) && nz1.m7903b(this.f15807a, ((t20) obj).f15807a);
    }

    public final int hashCode() {
        List list = this.f15807a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("EntityBatchUpdate(mutations=", ")", this.f15807a);
    }
}
