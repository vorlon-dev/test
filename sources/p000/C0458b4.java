package p000;

import com.music.innertube.models.body.Action$AddPlaylistAction$Companion;

/* JADX INFO: renamed from: b4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C0458b4 extends AbstractC2860u4 {
    public static final Action$AddPlaylistAction$Companion Companion = new Action$AddPlaylistAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f1290b;

    /* JADX INFO: renamed from: c */
    public final String f1291c;

    public /* synthetic */ C0458b4(int i, String str, String str2) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C0006a4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f1290b = "ACTION_ADD_PLAYLIST";
        } else {
            this.f1290b = str;
        }
        this.f1291c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0458b4)) {
            return false;
        }
        C0458b4 c0458b4 = (C0458b4) obj;
        return nz1.m7903b(this.f1290b, c0458b4.f1290b) && nz1.m7903b(this.f1291c, c0458b4.f1291c);
    }

    public final int hashCode() {
        return this.f1291c.hashCode() + (this.f1290b.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("AddPlaylistAction(action=", this.f1290b, ", addedFullListId=", this.f1291c, ")");
    }
}
