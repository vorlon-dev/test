package p000;

import com.music.innertube.models.comment.C1059x70a6c13b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class j30 {
    public static final C1059x70a6c13b Companion = new C1059x70a6c13b();

    /* JADX INFO: renamed from: a */
    public final String f8136a;

    /* JADX INFO: renamed from: b */
    public final String f8137b;

    public /* synthetic */ j30(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f8136a = null;
        } else {
            this.f8136a = str;
        }
        if ((i & 2) == 0) {
            this.f8137b = null;
        } else {
            this.f8137b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j30)) {
            return false;
        }
        j30 j30Var = (j30) obj;
        return nz1.m7903b(this.f8136a, j30Var.f8136a) && nz1.m7903b(this.f8137b, j30Var.f8137b);
    }

    public final int hashCode() {
        String str = this.f8136a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f8137b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("CommentViewModel(commentId=", this.f8136a, ", commentKey=", this.f8137b, ")");
    }
}
