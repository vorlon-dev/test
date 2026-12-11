package p000;

import com.music.innertube.models.response.PlayerResponse$StreamingData$Format$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gd3 {
    public static final PlayerResponse$StreamingData$Format$Companion Companion = new PlayerResponse$StreamingData$Format$Companion();

    /* JADX INFO: renamed from: a */
    public final int f5787a;

    /* JADX INFO: renamed from: b */
    public final String f5788b;

    /* JADX INFO: renamed from: c */
    public final String f5789c;

    /* JADX INFO: renamed from: d */
    public final int f5790d;

    /* JADX INFO: renamed from: e */
    public final Integer f5791e;

    /* JADX INFO: renamed from: f */
    public final Integer f5792f;

    /* JADX INFO: renamed from: g */
    public final Long f5793g;

    /* JADX INFO: renamed from: h */
    public final String f5794h;

    /* JADX INFO: renamed from: i */
    public final Integer f5795i;

    /* JADX INFO: renamed from: j */
    public final String f5796j;

    /* JADX INFO: renamed from: k */
    public final Integer f5797k;

    /* JADX INFO: renamed from: l */
    public final String f5798l;

    /* JADX INFO: renamed from: m */
    public final String f5799m;

    /* JADX INFO: renamed from: n */
    public final Integer f5800n;

    /* JADX INFO: renamed from: o */
    public final Integer f5801o;

    /* JADX INFO: renamed from: p */
    public final Double f5802p;

    /* JADX INFO: renamed from: q */
    public final Long f5803q;

    /* JADX INFO: renamed from: r */
    public final String f5804r;

    /* JADX INFO: renamed from: s */
    public final String f5805s;

    /* JADX INFO: renamed from: t */
    public final fd3 f5806t;

    public /* synthetic */ gd3(int i, int i2, String str, String str2, int i3, Integer num, Integer num2, Long l, String str3, Integer num3, String str4, Integer num4, String str5, String str6, Integer num5, Integer num6, Double d, Long l2, String str7, String str8, fd3 fd3Var) {
        if (1048575 != (i & 1048575)) {
            u30.m10260U(i, 1048575, dd3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5787a = i2;
        this.f5788b = str;
        this.f5789c = str2;
        this.f5790d = i3;
        this.f5791e = num;
        this.f5792f = num2;
        this.f5793g = l;
        this.f5794h = str3;
        this.f5795i = num3;
        this.f5796j = str4;
        this.f5797k = num4;
        this.f5798l = str5;
        this.f5799m = str6;
        this.f5800n = num5;
        this.f5801o = num6;
        this.f5802p = d;
        this.f5803q = l2;
        this.f5804r = str7;
        this.f5805s = str8;
        this.f5806t = fd3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd3)) {
            return false;
        }
        gd3 gd3Var = (gd3) obj;
        return this.f5787a == gd3Var.f5787a && nz1.m7903b(this.f5788b, gd3Var.f5788b) && nz1.m7903b(this.f5789c, gd3Var.f5789c) && this.f5790d == gd3Var.f5790d && nz1.m7903b(this.f5791e, gd3Var.f5791e) && nz1.m7903b(this.f5792f, gd3Var.f5792f) && nz1.m7903b(this.f5793g, gd3Var.f5793g) && nz1.m7903b(this.f5794h, gd3Var.f5794h) && nz1.m7903b(this.f5795i, gd3Var.f5795i) && nz1.m7903b(this.f5796j, gd3Var.f5796j) && nz1.m7903b(this.f5797k, gd3Var.f5797k) && nz1.m7903b(this.f5798l, gd3Var.f5798l) && nz1.m7903b(this.f5799m, gd3Var.f5799m) && nz1.m7903b(this.f5800n, gd3Var.f5800n) && nz1.m7903b(this.f5801o, gd3Var.f5801o) && nz1.m7903b(this.f5802p, gd3Var.f5802p) && nz1.m7903b(this.f5803q, gd3Var.f5803q) && nz1.m7903b(this.f5804r, gd3Var.f5804r) && nz1.m7903b(this.f5805s, gd3Var.f5805s) && nz1.m7903b(this.f5806t, gd3Var.f5806t);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f5787a) * 31;
        String str = this.f5788b;
        int iHashCode2 = (Integer.hashCode(this.f5790d) + ba0.m1367f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f5789c)) * 31;
        Integer num = this.f5791e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f5792f;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.f5793g;
        int iM1367f = ba0.m1367f((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31, 31, this.f5794h);
        Integer num3 = this.f5795i;
        int iHashCode5 = (iM1367f + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.f5796j;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.f5797k;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.f5798l;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f5799m;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.f5800n;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f5801o;
        int iHashCode11 = (iHashCode10 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Double d = this.f5802p;
        int iHashCode12 = (iHashCode11 + (d == null ? 0 : d.hashCode())) * 31;
        Long l2 = this.f5803q;
        int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.f5804r;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f5805s;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        fd3 fd3Var = this.f5806t;
        return iHashCode15 + (fd3Var != null ? fd3Var.hashCode() : 0);
    }

    public final String toString() {
        return "Format(itag=" + this.f5787a + ", url=" + this.f5788b + ", mimeType=" + this.f5789c + ", bitrate=" + this.f5790d + ", width=" + this.f5791e + ", height=" + this.f5792f + ", contentLength=" + this.f5793g + ", quality=" + this.f5794h + ", fps=" + this.f5795i + ", qualityLabel=" + this.f5796j + ", averageBitrate=" + this.f5797k + ", audioQuality=" + this.f5798l + ", approxDurationMs=" + this.f5799m + ", audioSampleRate=" + this.f5800n + ", audioChannels=" + this.f5801o + ", loudnessDb=" + this.f5802p + ", lastModified=" + this.f5803q + ", signatureCipher=" + this.f5804r + ", cipher=" + this.f5805s + ", audioTrack=" + this.f5806t + ")";
    }
}
