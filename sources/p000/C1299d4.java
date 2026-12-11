package p000;

import com.music.innertube.models.body.Action$AddVideoAction$Companion;

/* JADX INFO: renamed from: d4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1299d4 extends AbstractC2860u4 {
    public static final Action$AddVideoAction$Companion Companion = new Action$AddVideoAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f3430b;

    /* JADX INFO: renamed from: c */
    public final String f3431c;

    public /* synthetic */ C1299d4(int i, String str, String str2) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C0505c4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f3430b = "ACTION_ADD_VIDEO";
        } else {
            this.f3430b = str;
        }
        this.f3431c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299d4)) {
            return false;
        }
        C1299d4 c1299d4 = (C1299d4) obj;
        return nz1.m7903b(this.f3430b, c1299d4.f3430b) && nz1.m7903b(this.f3431c, c1299d4.f3431c);
    }

    public final int hashCode() {
        return this.f3431c.hashCode() + (this.f3430b.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("AddVideoAction(action=", this.f3430b, ", addedVideoId=", this.f3431c, ")");
    }
}
