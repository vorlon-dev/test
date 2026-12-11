package p000;

import com.music.innertube.models.body.Action$MoveVideoAction$Companion;

/* JADX INFO: renamed from: f4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1414f4 extends AbstractC2860u4 {
    public static final Action$MoveVideoAction$Companion Companion = new Action$MoveVideoAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f4761b;

    /* JADX INFO: renamed from: c */
    public final String f4762c;

    /* JADX INFO: renamed from: d */
    public final String f4763d;

    public /* synthetic */ C1414f4(int i, String str, String str2, String str3) {
        if (6 != (i & 6)) {
            u30.m10260U(i, 6, C1343e4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f4761b = "ACTION_MOVE_VIDEO_BEFORE";
        } else {
            this.f4761b = str;
        }
        this.f4762c = str2;
        this.f4763d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1414f4)) {
            return false;
        }
        C1414f4 c1414f4 = (C1414f4) obj;
        return nz1.m7903b(this.f4761b, c1414f4.f4761b) && nz1.m7903b(this.f4762c, c1414f4.f4762c) && nz1.m7903b(this.f4763d, c1414f4.f4763d);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(this.f4761b.hashCode() * 31, 31, this.f4762c);
        String str = this.f4763d;
        return iM1367f + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return vc4.m10665r(vc4.m10666s("MoveVideoAction(action=", this.f4761b, ", setVideoId=", this.f4762c, ", movedSetVideoIdSuccessor="), this.f4763d, ")");
    }
}
