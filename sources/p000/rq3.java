package p000;

import com.music.innertube.models.ReturnYouTubeDislikeResponse$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rq3 {
    public static final ReturnYouTubeDislikeResponse$Companion Companion = new ReturnYouTubeDislikeResponse$Companion();

    /* JADX INFO: renamed from: a */
    public final String f14947a;

    /* JADX INFO: renamed from: b */
    public final String f14948b;

    /* JADX INFO: renamed from: c */
    public final Integer f14949c;

    /* JADX INFO: renamed from: d */
    public final Integer f14950d;

    /* JADX INFO: renamed from: e */
    public final Double f14951e;

    /* JADX INFO: renamed from: f */
    public final Integer f14952f;

    /* JADX INFO: renamed from: g */
    public final Boolean f14953g;

    public /* synthetic */ rq3(int i, String str, String str2, Integer num, Integer num2, Double d, Integer num3, Boolean bool) {
        if ((i & 1) == 0) {
            this.f14947a = null;
        } else {
            this.f14947a = str;
        }
        if ((i & 2) == 0) {
            this.f14948b = null;
        } else {
            this.f14948b = str2;
        }
        if ((i & 4) == 0) {
            this.f14949c = null;
        } else {
            this.f14949c = num;
        }
        if ((i & 8) == 0) {
            this.f14950d = null;
        } else {
            this.f14950d = num2;
        }
        if ((i & 16) == 0) {
            this.f14951e = null;
        } else {
            this.f14951e = d;
        }
        if ((i & 32) == 0) {
            this.f14952f = null;
        } else {
            this.f14952f = num3;
        }
        if ((i & 64) == 0) {
            this.f14953g = null;
        } else {
            this.f14953g = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq3)) {
            return false;
        }
        rq3 rq3Var = (rq3) obj;
        return nz1.m7903b(this.f14947a, rq3Var.f14947a) && nz1.m7903b(this.f14948b, rq3Var.f14948b) && nz1.m7903b(this.f14949c, rq3Var.f14949c) && nz1.m7903b(this.f14950d, rq3Var.f14950d) && nz1.m7903b(this.f14951e, rq3Var.f14951e) && nz1.m7903b(this.f14952f, rq3Var.f14952f) && nz1.m7903b(this.f14953g, rq3Var.f14953g);
    }

    public final int hashCode() {
        String str = this.f14947a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f14948b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f14949c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f14950d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.f14951e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.f14952f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.f14953g;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("ReturnYouTubeDislikeResponse(id=", this.f14947a, ", dateCreated=", this.f14948b, ", likes=");
        sbM10666s.append(this.f14949c);
        sbM10666s.append(", dislikes=");
        sbM10666s.append(this.f14950d);
        sbM10666s.append(", rating=");
        sbM10666s.append(this.f14951e);
        sbM10666s.append(", viewCount=");
        sbM10666s.append(this.f14952f);
        sbM10666s.append(", deleted=");
        sbM10666s.append(this.f14953g);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }
}
