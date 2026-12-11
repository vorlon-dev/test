package p000;

import com.music.innertube.models.comment.CommentThreadRenderer$Replies$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class q30 {
    public static final CommentThreadRenderer$Replies$Companion Companion = new CommentThreadRenderer$Replies$Companion();

    /* JADX INFO: renamed from: a */
    public final p30 f13824a;

    public /* synthetic */ q30(int i, p30 p30Var) {
        if ((i & 1) == 0) {
            this.f13824a = null;
        } else {
            this.f13824a = p30Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q30) && nz1.m7903b(this.f13824a, ((q30) obj).f13824a);
    }

    public final int hashCode() {
        p30 p30Var = this.f13824a;
        if (p30Var == null) {
            return 0;
        }
        return p30Var.hashCode();
    }

    public final String toString() {
        return "Replies(commentRepliesRenderer=" + this.f13824a + ")";
    }
}
