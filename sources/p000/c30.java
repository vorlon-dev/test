package p000;

import com.music.innertube.models.comment.CommentResponse$OnResponseReceivedEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class c30 {
    public static final CommentResponse$OnResponseReceivedEndpoint$Companion Companion = new CommentResponse$OnResponseReceivedEndpoint$Companion();

    /* JADX INFO: renamed from: a */
    public final b30 f1984a;

    /* JADX INFO: renamed from: b */
    public final x20 f1985b;

    public /* synthetic */ c30(int i, b30 b30Var, x20 x20Var) {
        if ((i & 1) == 0) {
            this.f1984a = null;
        } else {
            this.f1984a = b30Var;
        }
        if ((i & 2) == 0) {
            this.f1985b = null;
        } else {
            this.f1985b = x20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c30)) {
            return false;
        }
        c30 c30Var = (c30) obj;
        return nz1.m7903b(this.f1984a, c30Var.f1984a) && nz1.m7903b(this.f1985b, c30Var.f1985b);
    }

    public final int hashCode() {
        b30 b30Var = this.f1984a;
        int iHashCode = (b30Var == null ? 0 : b30Var.hashCode()) * 31;
        x20 x20Var = this.f1985b;
        return iHashCode + (x20Var != null ? x20Var.hashCode() : 0);
    }

    public final String toString() {
        return "OnResponseReceivedEndpoint(reloadContinuationItemsCommand=" + this.f1984a + ", appendContinuationItemsAction=" + this.f1985b + ")";
    }
}
