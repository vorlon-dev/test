package p000;

import com.music.innertube.models.response.PlayerResponse$StreamingData$Format$AudioTrack$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class fd3 {
    public static final PlayerResponse$StreamingData$Format$AudioTrack$Companion Companion = new PlayerResponse$StreamingData$Format$AudioTrack$Companion();

    /* JADX INFO: renamed from: a */
    public final String f4955a;

    /* JADX INFO: renamed from: b */
    public final String f4956b;

    /* JADX INFO: renamed from: c */
    public final Boolean f4957c;

    public /* synthetic */ fd3(int i, String str, String str2, Boolean bool) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, ed3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4955a = str;
        this.f4956b = str2;
        this.f4957c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd3)) {
            return false;
        }
        fd3 fd3Var = (fd3) obj;
        return nz1.m7903b(this.f4955a, fd3Var.f4955a) && nz1.m7903b(this.f4956b, fd3Var.f4956b) && nz1.m7903b(this.f4957c, fd3Var.f4957c);
    }

    public final int hashCode() {
        String str = this.f4955a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f4956b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f4957c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("AudioTrack(displayName=", this.f4955a, ", id=", this.f4956b, ", isAutoDubbed=");
        sbM10666s.append(this.f4957c);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }
}
