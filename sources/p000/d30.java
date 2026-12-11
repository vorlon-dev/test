package p000;

import com.music.innertube.models.comment.CommentResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class d30 {
    public static final CommentResponse$Companion Companion = new CommentResponse$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f3412c = {tx3.m10190r(i62.f6985a, new C2686q2(22)), null};

    /* JADX INFO: renamed from: a */
    public final List f3413a;

    /* JADX INFO: renamed from: b */
    public final u20 f3414b;

    public /* synthetic */ d30(int i, List list, u20 u20Var) {
        if ((i & 1) == 0) {
            this.f3413a = null;
        } else {
            this.f3413a = list;
        }
        if ((i & 2) == 0) {
            this.f3414b = null;
        } else {
            this.f3414b = u20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d30)) {
            return false;
        }
        d30 d30Var = (d30) obj;
        return nz1.m7903b(this.f3413a, d30Var.f3413a) && nz1.m7903b(this.f3414b, d30Var.f3414b);
    }

    public final int hashCode() {
        List list = this.f3413a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        u20 u20Var = this.f3414b;
        return iHashCode + (u20Var != null ? u20Var.hashCode() : 0);
    }

    public final String toString() {
        return "CommentResponse(onResponseReceivedEndpoints=" + this.f3413a + ", frameworkUpdates=" + this.f3414b + ")";
    }
}
