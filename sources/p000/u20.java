package p000;

import com.music.innertube.models.comment.CommentResponse$FrameworkUpdates$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class u20 {
    public static final CommentResponse$FrameworkUpdates$Companion Companion = new CommentResponse$FrameworkUpdates$Companion();

    /* JADX INFO: renamed from: a */
    public final t20 f16679a;

    public /* synthetic */ u20(int i, t20 t20Var) {
        if ((i & 1) == 0) {
            this.f16679a = null;
        } else {
            this.f16679a = t20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u20) && nz1.m7903b(this.f16679a, ((u20) obj).f16679a);
    }

    public final int hashCode() {
        t20 t20Var = this.f16679a;
        if (t20Var == null) {
            return 0;
        }
        return t20Var.hashCode();
    }

    public final String toString() {
        return "FrameworkUpdates(entityBatchUpdate=" + this.f16679a + ")";
    }
}
