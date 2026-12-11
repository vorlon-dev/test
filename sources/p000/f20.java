package p000;

import com.music.innertube.models.comment.C1048x1d105c72;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class f20 {
    public static final C1048x1d105c72 Companion = new C1048x1d105c72();

    /* JADX INFO: renamed from: a */
    public final String f4741a;

    /* JADX INFO: renamed from: b */
    public final String f4742b;

    public /* synthetic */ f20(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f4741a = null;
        } else {
            this.f4741a = str;
        }
        if ((i & 2) == 0) {
            this.f4742b = null;
        } else {
            this.f4742b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f20)) {
            return false;
        }
        f20 f20Var = (f20) obj;
        return nz1.m7903b(this.f4741a, f20Var.f4741a) && nz1.m7903b(this.f4742b, f20Var.f4742b);
    }

    public final int hashCode() {
        String str = this.f4741a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f4742b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("Author(displayName=", this.f4741a, ", avatarThumbnailUrl=", this.f4742b, ")");
    }
}
