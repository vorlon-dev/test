package p000;

import com.music.innertube.models.body.Action$RemoveVideoAction$Companion;

/* JADX INFO: renamed from: l4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2447l4 extends AbstractC2860u4 {
    public static final Action$RemoveVideoAction$Companion Companion = new Action$RemoveVideoAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f9666b;

    /* JADX INFO: renamed from: c */
    public final String f9667c;

    /* JADX INFO: renamed from: d */
    public final String f9668d;

    public /* synthetic */ C2447l4(int i, String str, String str2, String str3) {
        if (6 != (i & 6)) {
            u30.m10260U(i, 6, C2400k4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f9666b = "ACTION_REMOVE_VIDEO";
        } else {
            this.f9666b = str;
        }
        this.f9667c = str2;
        this.f9668d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2447l4)) {
            return false;
        }
        C2447l4 c2447l4 = (C2447l4) obj;
        return nz1.m7903b(this.f9666b, c2447l4.f9666b) && nz1.m7903b(this.f9667c, c2447l4.f9667c) && nz1.m7903b(this.f9668d, c2447l4.f9668d);
    }

    public final int hashCode() {
        return this.f9668d.hashCode() + ba0.m1367f(this.f9666b.hashCode() * 31, 31, this.f9667c);
    }

    public final String toString() {
        return vc4.m10665r(vc4.m10666s("RemoveVideoAction(action=", this.f9666b, ", setVideoId=", this.f9667c, ", removedVideoId="), this.f9668d, ")");
    }
}
