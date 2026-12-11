package p000;

import com.music.innertube.models.QueueAddEndpoint$QueueTarget$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rj3 {
    public static final QueueAddEndpoint$QueueTarget$Companion Companion = new QueueAddEndpoint$QueueTarget$Companion();

    /* JADX INFO: renamed from: a */
    public final String f14825a;

    /* JADX INFO: renamed from: b */
    public final String f14826b;

    public /* synthetic */ rj3(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f14825a = null;
        } else {
            this.f14825a = str;
        }
        if ((i & 2) == 0) {
            this.f14826b = null;
        } else {
            this.f14826b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj3)) {
            return false;
        }
        rj3 rj3Var = (rj3) obj;
        return nz1.m7903b(this.f14825a, rj3Var.f14825a) && nz1.m7903b(this.f14826b, rj3Var.f14826b);
    }

    public final int hashCode() {
        String str = this.f14825a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f14826b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("QueueTarget(videoId=", this.f14825a, ", playlistId=", this.f14826b, ")");
    }
}
