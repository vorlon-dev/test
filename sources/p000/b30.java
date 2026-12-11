package p000;

import com.music.innertube.models.comment.C1058x56744b6d;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class b30 {
    public static final C1058x56744b6d Companion = new C1058x56744b6d();

    /* JADX INFO: renamed from: b */
    public static final w52[] f1275b = {tx3.m10190r(i62.f6985a, new C2686q2(25))};

    /* JADX INFO: renamed from: a */
    public final List f1276a;

    public /* synthetic */ b30(int i, List list) {
        if ((i & 1) == 0) {
            this.f1276a = null;
        } else {
            this.f1276a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b30) && nz1.m7903b(this.f1276a, ((b30) obj).f1276a);
    }

    public final int hashCode() {
        List list = this.f1276a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("ReloadContinuationItemsCommand(continuationItems=", ")", this.f1276a);
    }
}
