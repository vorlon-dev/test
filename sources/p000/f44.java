package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f44 extends hy4 {

    /* JADX INFO: renamed from: a */
    public final String f4801a;

    /* JADX INFO: renamed from: b */
    public final String f4802b;

    /* JADX INFO: renamed from: c */
    public final List f4803c;

    /* JADX INFO: renamed from: d */
    public final C2692q7 f4804d;

    /* JADX INFO: renamed from: e */
    public final Integer f4805e;

    /* JADX INFO: renamed from: f */
    public final String f4806f;

    /* JADX INFO: renamed from: g */
    public final String f4807g;

    /* JADX INFO: renamed from: h */
    public final boolean f4808h;

    /* JADX INFO: renamed from: i */
    public final fu4 f4809i;

    /* JADX INFO: renamed from: j */
    public final String f4810j;

    /* JADX INFO: renamed from: k */
    public final String f4811k;

    /* JADX INFO: renamed from: l */
    public final String f4812l;

    public f44(String str, String str2, List list, C2692q7 c2692q7, Integer num, String str3, String str4, boolean z, fu4 fu4Var, String str5, String str6, String str7, int i) {
        fu4Var = (i & 1024) != 0 ? null : fu4Var;
        str5 = (i & 2048) != 0 ? null : str5;
        str6 = (i & 4096) != 0 ? null : str6;
        str7 = (i & 8192) != 0 ? null : str7;
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.f4801a = str;
        this.f4802b = str2;
        this.f4803c = list;
        this.f4804d = c2692q7;
        this.f4805e = num;
        this.f4806f = str3;
        this.f4807g = str4;
        this.f4808h = z;
        this.f4809i = fu4Var;
        this.f4810j = str5;
        this.f4811k = str6;
        this.f4812l = str7;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3536a() {
        String str = this.f4806f;
        return (str == null || nz1.m7903b(str, "MUSIC_VIDEO_TYPE_ATV")) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f44)) {
            return false;
        }
        f44 f44Var = (f44) obj;
        return nz1.m7903b(this.f4801a, f44Var.f4801a) && nz1.m7903b(this.f4802b, f44Var.f4802b) && this.f4803c.equals(f44Var.f4803c) && nz1.m7903b(this.f4804d, f44Var.f4804d) && nz1.m7903b(this.f4805e, f44Var.f4805e) && nz1.m7903b(this.f4806f, f44Var.f4806f) && nz1.m7903b(this.f4807g, f44Var.f4807g) && this.f4808h == f44Var.f4808h && nz1.m7903b(this.f4809i, f44Var.f4809i) && nz1.m7903b(this.f4810j, f44Var.f4810j) && nz1.m7903b(this.f4811k, f44Var.f4811k) && nz1.m7903b(this.f4812l, f44Var.f4812l);
    }

    public final int hashCode() {
        int iM7627c = n32.m7627c(this.f4803c, ba0.m1367f(this.f4801a.hashCode() * 31, 31, this.f4802b), 31);
        C2692q7 c2692q7 = this.f4804d;
        int iHashCode = (iM7627c + (c2692q7 == null ? 0 : c2692q7.hashCode())) * 31;
        Integer num = this.f4805e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f4806f;
        int iM7626b = n32.m7626b(ba0.m1367f((iHashCode2 + (str == null ? 0 : str.hashCode())) * 29791, 31, this.f4807g), 31, this.f4808h);
        fu4 fu4Var = this.f4809i;
        int iHashCode3 = (iM7626b + (fu4Var == null ? 0 : fu4Var.hashCode())) * 31;
        String str2 = this.f4810j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4811k;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f4812l;
        return (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("SongItem(id=", this.f4801a, ", title=", this.f4802b, ", artists=");
        sbM10666s.append(this.f4803c);
        sbM10666s.append(", album=");
        sbM10666s.append(this.f4804d);
        sbM10666s.append(", duration=");
        sbM10666s.append(this.f4805e);
        sbM10666s.append(", musicVideoType=");
        sbM10666s.append(this.f4806f);
        sbM10666s.append(", chartPosition=null, chartChange=null, thumbnail=");
        sbM10666s.append(this.f4807g);
        sbM10666s.append(", explicit=");
        sbM10666s.append(this.f4808h);
        sbM10666s.append(", endpoint=");
        sbM10666s.append(this.f4809i);
        sbM10666s.append(", setVideoId=");
        sbM10666s.append(this.f4810j);
        sbM10666s.append(", libraryAddToken=");
        return ba0.m1380s(sbM10666s, this.f4811k, ", libraryRemoveToken=", this.f4812l, ", historyRemoveToken=null)");
    }
}
