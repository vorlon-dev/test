package p000;

import com.music.innertube.models.comment.C1049x824d9e8d;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class k20 {
    public static final C1049x824d9e8d Companion = new C1049x824d9e8d();

    /* JADX INFO: renamed from: a */
    public final String f8859a;

    /* JADX INFO: renamed from: b */
    public final j20 f8860b;

    /* JADX INFO: renamed from: c */
    public final f20 f8861c;

    /* JADX INFO: renamed from: d */
    public final p20 f8862d;

    public /* synthetic */ k20(int i, String str, j20 j20Var, f20 f20Var, p20 p20Var) {
        if ((i & 1) == 0) {
            this.f8859a = null;
        } else {
            this.f8859a = str;
        }
        if ((i & 2) == 0) {
            this.f8860b = null;
        } else {
            this.f8860b = j20Var;
        }
        if ((i & 4) == 0) {
            this.f8861c = null;
        } else {
            this.f8861c = f20Var;
        }
        if ((i & 8) == 0) {
            this.f8862d = null;
        } else {
            this.f8862d = p20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k20)) {
            return false;
        }
        k20 k20Var = (k20) obj;
        return nz1.m7903b(this.f8859a, k20Var.f8859a) && nz1.m7903b(this.f8860b, k20Var.f8860b) && nz1.m7903b(this.f8861c, k20Var.f8861c) && nz1.m7903b(this.f8862d, k20Var.f8862d);
    }

    public final int hashCode() {
        String str = this.f8859a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        j20 j20Var = this.f8860b;
        int iHashCode2 = (iHashCode + (j20Var == null ? 0 : j20Var.hashCode())) * 31;
        f20 f20Var = this.f8861c;
        int iHashCode3 = (iHashCode2 + (f20Var == null ? 0 : f20Var.hashCode())) * 31;
        p20 p20Var = this.f8862d;
        return iHashCode3 + (p20Var != null ? p20Var.hashCode() : 0);
    }

    public final String toString() {
        return "CommentEntityPayload(key=" + this.f8859a + ", properties=" + this.f8860b + ", author=" + this.f8861c + ", toolbar=" + this.f8862d + ")";
    }
}
