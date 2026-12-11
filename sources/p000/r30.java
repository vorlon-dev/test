package p000;

import com.music.innertube.models.comment.CommentThreadRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class r30 {
    public static final CommentThreadRenderer$Companion Companion = new CommentThreadRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final g30 f14541a;

    /* JADX INFO: renamed from: b */
    public final k30 f14542b;

    /* JADX INFO: renamed from: c */
    public final q30 f14543c;

    public /* synthetic */ r30(int i, g30 g30Var, k30 k30Var, q30 q30Var) {
        if ((i & 1) == 0) {
            this.f14541a = null;
        } else {
            this.f14541a = g30Var;
        }
        if ((i & 2) == 0) {
            this.f14542b = null;
        } else {
            this.f14542b = k30Var;
        }
        if ((i & 4) == 0) {
            this.f14543c = null;
        } else {
            this.f14543c = q30Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r30)) {
            return false;
        }
        r30 r30Var = (r30) obj;
        return nz1.m7903b(this.f14541a, r30Var.f14541a) && nz1.m7903b(this.f14542b, r30Var.f14542b) && nz1.m7903b(this.f14543c, r30Var.f14543c);
    }

    public final int hashCode() {
        g30 g30Var = this.f14541a;
        int iHashCode = (g30Var == null ? 0 : g30Var.hashCode()) * 31;
        k30 k30Var = this.f14542b;
        int iHashCode2 = (iHashCode + (k30Var == null ? 0 : k30Var.hashCode())) * 31;
        q30 q30Var = this.f14543c;
        return iHashCode2 + (q30Var != null ? q30Var.hashCode() : 0);
    }

    public final String toString() {
        return "CommentThreadRenderer(comment=" + this.f14541a + ", commentViewModel=" + this.f14542b + ", replies=" + this.f14543c + ")";
    }
}
