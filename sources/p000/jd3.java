package p000;

import com.music.innertube.models.response.PlayerResponse$VideoDetails$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jd3 {
    public static final PlayerResponse$VideoDetails$Companion Companion = new PlayerResponse$VideoDetails$Companion();

    /* JADX INFO: renamed from: a */
    public final String f8355a;

    /* JADX INFO: renamed from: b */
    public final String f8356b;

    /* JADX INFO: renamed from: c */
    public final String f8357c;

    /* JADX INFO: renamed from: d */
    public final String f8358d;

    /* JADX INFO: renamed from: e */
    public final String f8359e;

    /* JADX INFO: renamed from: f */
    public final String f8360f;

    /* JADX INFO: renamed from: g */
    public final String f8361g;

    /* JADX INFO: renamed from: h */
    public final je4 f8362h;

    public /* synthetic */ jd3(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, je4 je4Var) {
        if (255 != (i & 255)) {
            u30.m10260U(i, 255, id3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8355a = str;
        this.f8356b = str2;
        this.f8357c = str3;
        this.f8358d = str4;
        this.f8359e = str5;
        this.f8360f = str6;
        this.f8361g = str7;
        this.f8362h = je4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd3)) {
            return false;
        }
        jd3 jd3Var = (jd3) obj;
        return nz1.m7903b(this.f8355a, jd3Var.f8355a) && nz1.m7903b(this.f8356b, jd3Var.f8356b) && nz1.m7903b(this.f8357c, jd3Var.f8357c) && nz1.m7903b(this.f8358d, jd3Var.f8358d) && nz1.m7903b(this.f8359e, jd3Var.f8359e) && nz1.m7903b(this.f8360f, jd3Var.f8360f) && nz1.m7903b(this.f8361g, jd3Var.f8361g) && nz1.m7903b(this.f8362h, jd3Var.f8362h);
    }

    public final int hashCode() {
        int iHashCode = this.f8355a.hashCode() * 31;
        String str = this.f8356b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f8357c;
        int iM1367f = ba0.m1367f(ba0.m1367f((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f8358d), 31, this.f8359e);
        String str3 = this.f8360f;
        int iHashCode3 = (iM1367f + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8361g;
        return this.f8362h.f8379a.hashCode() + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("VideoDetails(videoId=", this.f8355a, ", title=", this.f8356b, ", author=");
        ba0.m1356B(sbM10666s, this.f8357c, ", channelId=", this.f8358d, ", lengthSeconds=");
        ba0.m1356B(sbM10666s, this.f8359e, ", musicVideoType=", this.f8360f, ", viewCount=");
        sbM10666s.append(this.f8361g);
        sbM10666s.append(", thumbnail=");
        sbM10666s.append(this.f8362h);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }
}
