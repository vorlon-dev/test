package p000;

import com.music.innertube.models.body.Action$RenamePlaylistAction$Companion;

/* JADX INFO: renamed from: n4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2549n4 extends AbstractC2860u4 {
    public static final Action$RenamePlaylistAction$Companion Companion = new Action$RenamePlaylistAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f10959b;

    /* JADX INFO: renamed from: c */
    public final String f10960c;

    public /* synthetic */ C2549n4(int i, String str, String str2) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C2508m4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f10959b = "ACTION_SET_PLAYLIST_NAME";
        } else {
            this.f10959b = str;
        }
        this.f10960c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2549n4)) {
            return false;
        }
        C2549n4 c2549n4 = (C2549n4) obj;
        return nz1.m7903b(this.f10959b, c2549n4.f10959b) && nz1.m7903b(this.f10960c, c2549n4.f10960c);
    }

    public final int hashCode() {
        return this.f10960c.hashCode() + (this.f10959b.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("RenamePlaylistAction(action=", this.f10959b, ", playlistName=", this.f10960c, ")");
    }
}
