package p000;

import com.music.innertube.models.comment.CommentThreadRenderer$Replies$CommentRepliesRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class p30 {
    public static final CommentThreadRenderer$Replies$CommentRepliesRenderer$Companion Companion = new CommentThreadRenderer$Replies$CommentRepliesRenderer$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f13100d = {tx3.m10190r(i62.f6985a, new C2686q2(26)), null, null};

    /* JADX INFO: renamed from: a */
    public final List f13101a;

    /* JADX INFO: renamed from: b */
    public final C2672pt f13102b;

    /* JADX INFO: renamed from: c */
    public final C2672pt f13103c;

    public /* synthetic */ p30(int i, List list, C2672pt c2672pt, C2672pt c2672pt2) {
        if ((i & 1) == 0) {
            this.f13101a = null;
        } else {
            this.f13101a = list;
        }
        if ((i & 2) == 0) {
            this.f13102b = null;
        } else {
            this.f13102b = c2672pt;
        }
        if ((i & 4) == 0) {
            this.f13103c = null;
        } else {
            this.f13103c = c2672pt2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p30)) {
            return false;
        }
        p30 p30Var = (p30) obj;
        return nz1.m7903b(this.f13101a, p30Var.f13101a) && nz1.m7903b(this.f13102b, p30Var.f13102b) && nz1.m7903b(this.f13103c, p30Var.f13103c);
    }

    public final int hashCode() {
        List list = this.f13101a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C2672pt c2672pt = this.f13102b;
        int iHashCode2 = (iHashCode + (c2672pt == null ? 0 : c2672pt.f13659a.hashCode())) * 31;
        C2672pt c2672pt2 = this.f13103c;
        return iHashCode2 + (c2672pt2 != null ? c2672pt2.f13659a.hashCode() : 0);
    }

    public final String toString() {
        return "CommentRepliesRenderer(contents=" + this.f13101a + ", viewReplies=" + this.f13102b + ", hideReplies=" + this.f13103c + ")";
    }
}
