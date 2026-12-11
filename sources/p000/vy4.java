package p000;

import com.music.innertube.models.YouTubeClient$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class vy4 {
    public static final YouTubeClient$Companion Companion = new YouTubeClient$Companion();

    /* JADX INFO: renamed from: s */
    public static final vy4 f17966s = new vy4("WEB_REMIX", "1.20260213.01.00", "67", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0", null, null, null, null, null, null, null, null, null, true, false, true, 90096);

    /* JADX INFO: renamed from: t */
    public static final vy4 f17967t = new vy4("ANDROID_VR", "1.65.10", "28", "com.google.android.apps.youtube.vr.oculus/1.65.10 (Linux; U; Android 12L; eureka-user Build/SQ3A.220605.009.A1) gzip", "Android", "12L", "Oculus", "Quest 3", "32", null, null, null, "Android VR 1.65", false, false, false, 216576);

    /* JADX INFO: renamed from: u */
    public static final vy4 f17968u = new vy4("VISIONOS", "0.1", "101", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.0 Safari/605.1.15", "visionOS", "1.3.21O771", "Apple", "RealityDevice14,1", null, null, null, null, "visionOS", false, false, false, 216832);

    /* JADX INFO: renamed from: a */
    public final String f17969a;

    /* JADX INFO: renamed from: b */
    public final String f17970b;

    /* JADX INFO: renamed from: c */
    public final String f17971c;

    /* JADX INFO: renamed from: d */
    public final String f17972d;

    /* JADX INFO: renamed from: e */
    public final String f17973e;

    /* JADX INFO: renamed from: f */
    public final String f17974f;

    /* JADX INFO: renamed from: g */
    public final String f17975g;

    /* JADX INFO: renamed from: h */
    public final String f17976h;

    /* JADX INFO: renamed from: i */
    public final String f17977i;

    /* JADX INFO: renamed from: j */
    public final String f17978j;

    /* JADX INFO: renamed from: k */
    public final String f17979k;

    /* JADX INFO: renamed from: l */
    public final String f17980l;

    /* JADX INFO: renamed from: m */
    public final String f17981m;

    /* JADX INFO: renamed from: n */
    public final boolean f17982n;

    /* JADX INFO: renamed from: o */
    public final boolean f17983o;

    /* JADX INFO: renamed from: p */
    public final boolean f17984p;

    /* JADX INFO: renamed from: q */
    public final boolean f17985q;

    /* JADX INFO: renamed from: r */
    public final boolean f17986r;

    public /* synthetic */ vy4(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, uy4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f17969a = str;
        this.f17970b = str2;
        this.f17971c = str3;
        this.f17972d = str4;
        if ((i & 16) == 0) {
            this.f17973e = null;
        } else {
            this.f17973e = str5;
        }
        if ((i & 32) == 0) {
            this.f17974f = null;
        } else {
            this.f17974f = str6;
        }
        if ((i & 64) == 0) {
            this.f17975g = null;
        } else {
            this.f17975g = str7;
        }
        if ((i & 128) == 0) {
            this.f17976h = null;
        } else {
            this.f17976h = str8;
        }
        if ((i & 256) == 0) {
            this.f17977i = null;
        } else {
            this.f17977i = str9;
        }
        if ((i & 512) == 0) {
            this.f17978j = null;
        } else {
            this.f17978j = str10;
        }
        if ((i & 1024) == 0) {
            this.f17979k = null;
        } else {
            this.f17979k = str11;
        }
        if ((i & 2048) == 0) {
            this.f17980l = null;
        } else {
            this.f17980l = str12;
        }
        if ((i & 4096) == 0) {
            this.f17981m = null;
        } else {
            this.f17981m = str13;
        }
        if ((i & 8192) == 0) {
            this.f17982n = false;
        } else {
            this.f17982n = z;
        }
        if ((i & 16384) == 0) {
            this.f17983o = false;
        } else {
            this.f17983o = z2;
        }
        if ((32768 & i) == 0) {
            this.f17984p = false;
        } else {
            this.f17984p = z3;
        }
        if ((65536 & i) == 0) {
            this.f17985q = false;
        } else {
            this.f17985q = z4;
        }
        if ((i & 131072) == 0) {
            this.f17986r = false;
        } else {
            this.f17986r = z5;
        }
    }

    /* JADX INFO: renamed from: a */
    public final n80 m10789a(x05 x05Var, String str) {
        x05Var.getClass();
        return new n80(new c80(this.f17969a, this.f17970b, this.f17973e, this.f17974f, this.f17975g, this.f17976h, this.f17977i, x05Var.f18644a, x05Var.f18645b, str), null, new f80(), new k80(1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy4)) {
            return false;
        }
        vy4 vy4Var = (vy4) obj;
        return nz1.m7903b(this.f17969a, vy4Var.f17969a) && nz1.m7903b(this.f17970b, vy4Var.f17970b) && nz1.m7903b(this.f17971c, vy4Var.f17971c) && nz1.m7903b(this.f17972d, vy4Var.f17972d) && nz1.m7903b(this.f17973e, vy4Var.f17973e) && nz1.m7903b(this.f17974f, vy4Var.f17974f) && nz1.m7903b(this.f17975g, vy4Var.f17975g) && nz1.m7903b(this.f17976h, vy4Var.f17976h) && nz1.m7903b(this.f17977i, vy4Var.f17977i) && nz1.m7903b(this.f17978j, vy4Var.f17978j) && nz1.m7903b(this.f17979k, vy4Var.f17979k) && nz1.m7903b(this.f17980l, vy4Var.f17980l) && nz1.m7903b(this.f17981m, vy4Var.f17981m) && this.f17982n == vy4Var.f17982n && this.f17983o == vy4Var.f17983o && this.f17984p == vy4Var.f17984p && this.f17985q == vy4Var.f17985q && this.f17986r == vy4Var.f17986r;
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(ba0.m1367f(ba0.m1367f(this.f17969a.hashCode() * 31, 31, this.f17970b), 31, this.f17971c), 31, this.f17972d);
        String str = this.f17973e;
        int iHashCode = (iM1367f + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f17974f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f17975g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f17976h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f17977i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f17978j;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f17979k;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f17980l;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f17981m;
        return Boolean.hashCode(this.f17986r) + n32.m7626b(n32.m7626b(n32.m7626b(n32.m7626b((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31, 31, this.f17982n), 31, this.f17983o), 31, this.f17984p), 31, this.f17985q);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("YouTubeClient(clientName=", this.f17969a, ", clientVersion=", this.f17970b, ", clientId=");
        ba0.m1356B(sbM10666s, this.f17971c, ", userAgent=", this.f17972d, ", osName=");
        ba0.m1356B(sbM10666s, this.f17973e, ", osVersion=", this.f17974f, ", deviceMake=");
        ba0.m1356B(sbM10666s, this.f17975g, ", deviceModel=", this.f17976h, ", androidSdkVersion=");
        ba0.m1356B(sbM10666s, this.f17977i, ", buildId=", this.f17978j, ", cronetVersion=");
        ba0.m1356B(sbM10666s, this.f17979k, ", packageName=", this.f17980l, ", friendlyName=");
        sbM10666s.append(this.f17981m);
        sbM10666s.append(", loginSupported=");
        sbM10666s.append(this.f17982n);
        sbM10666s.append(", loginRequired=");
        sbM10666s.append(this.f17983o);
        sbM10666s.append(", useSignatureTimestamp=");
        sbM10666s.append(this.f17984p);
        sbM10666s.append(", isEmbedded=");
        sbM10666s.append(this.f17985q);
        sbM10666s.append(", useWebPoTokens=");
        sbM10666s.append(this.f17986r);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    public vy4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, boolean z2, boolean z3, int i) {
        String str14 = (i & 16) != 0 ? null : str5;
        String str15 = (i & 32) != 0 ? null : str6;
        String str16 = (i & 64) != 0 ? null : str7;
        String str17 = (i & 128) != 0 ? null : str8;
        String str18 = (i & 256) != 0 ? null : str9;
        String str19 = (i & 512) != 0 ? null : str10;
        String str20 = (i & 1024) != 0 ? null : str11;
        String str21 = (i & 2048) != 0 ? null : str12;
        String str22 = (i & 4096) == 0 ? str13 : null;
        boolean z4 = (i & 8192) != 0 ? false : z;
        boolean z5 = (i & 16384) != 0 ? false : z2;
        boolean z6 = (32768 & i) != 0 ? false : z3;
        boolean z7 = (65536 & i) == 0;
        boolean z8 = (i & 131072) == 0;
        this.f17969a = str;
        this.f17970b = str2;
        this.f17971c = str3;
        this.f17972d = str4;
        this.f17973e = str14;
        this.f17974f = str15;
        this.f17975g = str16;
        this.f17976h = str17;
        this.f17977i = str18;
        this.f17978j = str19;
        this.f17979k = str20;
        this.f17980l = str21;
        this.f17981m = str22;
        this.f17982n = z4;
        this.f17983o = z5;
        this.f17984p = z6;
        this.f17985q = z7;
        this.f17986r = z8;
    }
}
