package p000;

import com.music.innertube.models.WatchEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class fu4 extends yr0 {
    public static final WatchEndpoint$Companion Companion = new WatchEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public final String f5410b;

    /* JADX INFO: renamed from: c */
    public final String f5411c;

    /* JADX INFO: renamed from: d */
    public final String f5412d;

    /* JADX INFO: renamed from: e */
    public final String f5413e;

    /* JADX INFO: renamed from: f */
    public final Integer f5414f;

    /* JADX INFO: renamed from: g */
    public final eu4 f5415g;

    public /* synthetic */ fu4(int i, String str, String str2, String str3, String str4, Integer num, eu4 eu4Var) {
        if ((i & 1) == 0) {
            this.f5410b = null;
        } else {
            this.f5410b = str;
        }
        if ((i & 2) == 0) {
            this.f5411c = null;
        } else {
            this.f5411c = str2;
        }
        if ((i & 4) == 0) {
            this.f5412d = null;
        } else {
            this.f5412d = str3;
        }
        if ((i & 8) == 0) {
            this.f5413e = null;
        } else {
            this.f5413e = str4;
        }
        if ((i & 16) == 0) {
            this.f5414f = null;
        } else {
            this.f5414f = num;
        }
        if ((i & 32) == 0) {
            this.f5415g = null;
        } else {
            this.f5415g = eu4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu4)) {
            return false;
        }
        fu4 fu4Var = (fu4) obj;
        return nz1.m7903b(this.f5410b, fu4Var.f5410b) && nz1.m7903b(this.f5411c, fu4Var.f5411c) && nz1.m7903b(this.f5412d, fu4Var.f5412d) && nz1.m7903b(this.f5413e, fu4Var.f5413e) && nz1.m7903b(this.f5414f, fu4Var.f5414f) && nz1.m7903b(this.f5415g, fu4Var.f5415g);
    }

    public final int hashCode() {
        String str = this.f5410b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f5411c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f5412d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f5413e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f5414f;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        eu4 eu4Var = this.f5415g;
        return iHashCode5 + (eu4Var != null ? eu4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("WatchEndpoint(videoId=", this.f5410b, ", playlistId=", this.f5411c, ", playlistSetVideoId=");
        ba0.m1356B(sbM10666s, this.f5412d, ", params=", this.f5413e, ", index=");
        sbM10666s.append(this.f5414f);
        sbM10666s.append(", watchEndpointMusicSupportedConfigs=");
        sbM10666s.append(this.f5415g);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    public fu4(String str) {
        this.f5410b = str;
        this.f5411c = null;
        this.f5412d = null;
        this.f5413e = null;
        this.f5414f = null;
        this.f5415g = null;
    }
}
