package p000;

import com.music.innertube.models.comment.C1053x191e12e5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class m20 {
    public static final C1053x191e12e5 Companion = new C1053x191e12e5();

    /* JADX INFO: renamed from: a */
    public final String f10314a;

    /* JADX INFO: renamed from: b */
    public final String f10315b;

    /* JADX INFO: renamed from: c */
    public final String f10316c;

    public /* synthetic */ m20(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.f10314a = null;
        } else {
            this.f10314a = str;
        }
        if ((i & 2) == 0) {
            this.f10315b = null;
        } else {
            this.f10315b = str2;
        }
        if ((i & 4) == 0) {
            this.f10316c = null;
        } else {
            this.f10316c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m20)) {
            return false;
        }
        m20 m20Var = (m20) obj;
        return nz1.m7903b(this.f10314a, m20Var.f10314a) && nz1.m7903b(this.f10315b, m20Var.f10315b) && nz1.m7903b(this.f10316c, m20Var.f10316c);
    }

    public final int hashCode() {
        String str = this.f10314a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f10315b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10316c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10665r(vc4.m10666s("EngagementToolbarStateEntityPayload(key=", this.f10314a, ", likeState=", this.f10315b, ", heartState="), this.f10316c, ")");
    }
}
