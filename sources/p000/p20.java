package p000;

import com.music.innertube.models.comment.C1055x33623f80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class p20 {
    public static final C1055x33623f80 Companion = new C1055x33623f80();

    /* JADX INFO: renamed from: a */
    public final String f13086a;

    /* JADX INFO: renamed from: b */
    public final String f13087b;

    /* JADX INFO: renamed from: c */
    public final String f13088c;

    public /* synthetic */ p20(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.f13086a = null;
        } else {
            this.f13086a = str;
        }
        if ((i & 2) == 0) {
            this.f13087b = null;
        } else {
            this.f13087b = str2;
        }
        if ((i & 4) == 0) {
            this.f13088c = null;
        } else {
            this.f13088c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p20)) {
            return false;
        }
        p20 p20Var = (p20) obj;
        return nz1.m7903b(this.f13086a, p20Var.f13086a) && nz1.m7903b(this.f13087b, p20Var.f13087b) && nz1.m7903b(this.f13088c, p20Var.f13088c);
    }

    public final int hashCode() {
        String str = this.f13086a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f13087b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f13088c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10665r(vc4.m10666s("Toolbar(likeCountNotliked=", this.f13086a, ", likeCountLiked=", this.f13087b, ", replyCount="), this.f13088c, ")");
    }
}
