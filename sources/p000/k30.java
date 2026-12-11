package p000;

import com.music.innertube.models.comment.CommentThreadRenderer$CommentViewModelWrapper$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class k30 {
    public static final CommentThreadRenderer$CommentViewModelWrapper$Companion Companion = new CommentThreadRenderer$CommentViewModelWrapper$Companion();

    /* JADX INFO: renamed from: a */
    public final j30 f8922a;

    public /* synthetic */ k30(int i, j30 j30Var) {
        if ((i & 1) == 0) {
            this.f8922a = null;
        } else {
            this.f8922a = j30Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k30) && nz1.m7903b(this.f8922a, ((k30) obj).f8922a);
    }

    public final int hashCode() {
        j30 j30Var = this.f8922a;
        if (j30Var == null) {
            return 0;
        }
        return j30Var.hashCode();
    }

    public final String toString() {
        return "CommentViewModelWrapper(commentViewModel=" + this.f8922a + ")";
    }
}
