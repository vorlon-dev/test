package p000;

import com.music.innertube.models.comment.CommentThreadRenderer$Comment$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class g30 {
    public static final CommentThreadRenderer$Comment$Companion Companion = new CommentThreadRenderer$Comment$Companion();

    /* JADX INFO: renamed from: a */
    public final x10 f5566a;

    public /* synthetic */ g30(int i, x10 x10Var) {
        if ((i & 1) == 0) {
            this.f5566a = null;
        } else {
            this.f5566a = x10Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g30) && nz1.m7903b(this.f5566a, ((g30) obj).f5566a);
    }

    public final int hashCode() {
        x10 x10Var = this.f5566a;
        if (x10Var == null) {
            return 0;
        }
        return x10Var.hashCode();
    }

    public final String toString() {
        return "Comment(commentRenderer=" + this.f5566a + ")";
    }
}
