package p000;

import com.music.innertube.models.comment.C1050xb80e8e9a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class j20 {
    public static final C1050xb80e8e9a Companion = new C1050xb80e8e9a();

    /* JADX INFO: renamed from: a */
    public final String f8117a;

    /* JADX INFO: renamed from: b */
    public final i20 f8118b;

    /* JADX INFO: renamed from: c */
    public final String f8119c;

    /* JADX INFO: renamed from: d */
    public final String f8120d;

    /* JADX INFO: renamed from: e */
    public final String f8121e;

    public /* synthetic */ j20(int i, String str, i20 i20Var, String str2, String str3, String str4) {
        if ((i & 1) == 0) {
            this.f8117a = null;
        } else {
            this.f8117a = str;
        }
        if ((i & 2) == 0) {
            this.f8118b = null;
        } else {
            this.f8118b = i20Var;
        }
        if ((i & 4) == 0) {
            this.f8119c = null;
        } else {
            this.f8119c = str2;
        }
        if ((i & 8) == 0) {
            this.f8120d = null;
        } else {
            this.f8120d = str3;
        }
        if ((i & 16) == 0) {
            this.f8121e = null;
        } else {
            this.f8121e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j20)) {
            return false;
        }
        j20 j20Var = (j20) obj;
        return nz1.m7903b(this.f8117a, j20Var.f8117a) && nz1.m7903b(this.f8118b, j20Var.f8118b) && nz1.m7903b(this.f8119c, j20Var.f8119c) && nz1.m7903b(this.f8120d, j20Var.f8120d) && nz1.m7903b(this.f8121e, j20Var.f8121e);
    }

    public final int hashCode() {
        String str = this.f8117a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        i20 i20Var = this.f8118b;
        int iHashCode2 = (iHashCode + (i20Var == null ? 0 : i20Var.hashCode())) * 31;
        String str2 = this.f8119c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8120d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8121e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Properties(commentId=");
        sb.append(this.f8117a);
        sb.append(", content=");
        sb.append(this.f8118b);
        sb.append(", publishedTime=");
        ba0.m1356B(sb, this.f8119c, ", toolbarStateKey=", this.f8120d, ", toolbarSurfaceKey=");
        return vc4.m10665r(sb, this.f8121e, ")");
    }
}
