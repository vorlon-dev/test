package p000;

import com.music.innertube.models.comment.C1056x858026c3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class x20 {
    public static final C1056x858026c3 Companion = new C1056x858026c3();

    /* JADX INFO: renamed from: b */
    public static final w52[] f18675b = {tx3.m10190r(i62.f6985a, new C2686q2(24))};

    /* JADX INFO: renamed from: a */
    public final List f18676a;

    public /* synthetic */ x20(int i, List list) {
        if ((i & 1) == 0) {
            this.f18676a = null;
        } else {
            this.f18676a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x20) && nz1.m7903b(this.f18676a, ((x20) obj).f18676a);
    }

    public final int hashCode() {
        List list = this.f18676a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("AppendContinuationItemsAction(continuationItems=", ")", this.f18676a);
    }
}
