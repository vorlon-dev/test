package p000;

import com.music.innertube.models.comment.CommentRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class x10 {
    public static final CommentRenderer$Companion Companion = new CommentRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f18651a;

    /* JADX INFO: renamed from: b */
    public final je4 f18652b;

    /* JADX INFO: renamed from: c */
    public final wr3 f18653c;

    /* JADX INFO: renamed from: d */
    public final wr3 f18654d;

    /* JADX INFO: renamed from: e */
    public final xr2 f18655e;

    /* JADX INFO: renamed from: f */
    public final String f18656f;

    /* JADX INFO: renamed from: g */
    public final wr3 f18657g;

    /* JADX INFO: renamed from: h */
    public final String f18658h;

    /* JADX INFO: renamed from: i */
    public final Integer f18659i;

    public /* synthetic */ x10(int i, wr3 wr3Var, je4 je4Var, wr3 wr3Var2, wr3 wr3Var3, xr2 xr2Var, String str, wr3 wr3Var4, String str2, Integer num) {
        if ((i & 1) == 0) {
            this.f18651a = null;
        } else {
            this.f18651a = wr3Var;
        }
        if ((i & 2) == 0) {
            this.f18652b = null;
        } else {
            this.f18652b = je4Var;
        }
        if ((i & 4) == 0) {
            this.f18653c = null;
        } else {
            this.f18653c = wr3Var2;
        }
        if ((i & 8) == 0) {
            this.f18654d = null;
        } else {
            this.f18654d = wr3Var3;
        }
        if ((i & 16) == 0) {
            this.f18655e = null;
        } else {
            this.f18655e = xr2Var;
        }
        if ((i & 32) == 0) {
            this.f18656f = null;
        } else {
            this.f18656f = str;
        }
        if ((i & 64) == 0) {
            this.f18657g = null;
        } else {
            this.f18657g = wr3Var4;
        }
        if ((i & 128) == 0) {
            this.f18658h = null;
        } else {
            this.f18658h = str2;
        }
        if ((i & 256) == 0) {
            this.f18659i = null;
        } else {
            this.f18659i = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x10)) {
            return false;
        }
        x10 x10Var = (x10) obj;
        return nz1.m7903b(this.f18651a, x10Var.f18651a) && nz1.m7903b(this.f18652b, x10Var.f18652b) && nz1.m7903b(this.f18653c, x10Var.f18653c) && nz1.m7903b(this.f18654d, x10Var.f18654d) && nz1.m7903b(this.f18655e, x10Var.f18655e) && nz1.m7903b(this.f18656f, x10Var.f18656f) && nz1.m7903b(this.f18657g, x10Var.f18657g) && nz1.m7903b(this.f18658h, x10Var.f18658h) && nz1.m7903b(this.f18659i, x10Var.f18659i);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f18651a;
        int iHashCode = (wr3Var == null ? 0 : wr3Var.hashCode()) * 31;
        je4 je4Var = this.f18652b;
        int iHashCode2 = (iHashCode + (je4Var == null ? 0 : je4Var.f8379a.hashCode())) * 31;
        wr3 wr3Var2 = this.f18653c;
        int iHashCode3 = (iHashCode2 + (wr3Var2 == null ? 0 : wr3Var2.hashCode())) * 31;
        wr3 wr3Var3 = this.f18654d;
        int iHashCode4 = (iHashCode3 + (wr3Var3 == null ? 0 : wr3Var3.hashCode())) * 31;
        xr2 xr2Var = this.f18655e;
        int iHashCode5 = (iHashCode4 + (xr2Var == null ? 0 : xr2Var.hashCode())) * 31;
        String str = this.f18656f;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        wr3 wr3Var4 = this.f18657g;
        int iHashCode7 = (iHashCode6 + (wr3Var4 == null ? 0 : wr3Var4.hashCode())) * 31;
        String str2 = this.f18658h;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f18659i;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "CommentRenderer(authorText=" + this.f18651a + ", authorThumbnail=" + this.f18652b + ", contentText=" + this.f18653c + ", publishedTimeText=" + this.f18654d + ", authorEndpoint=" + this.f18655e + ", commentId=" + this.f18656f + ", voteCount=" + this.f18657g + ", voteStatus=" + this.f18658h + ", replyCount=" + this.f18659i + ")";
    }
}
