package p000;

import com.music.innertube.models.MusicQueueRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class np2 {
    public static final MusicQueueRenderer$Content$Companion Companion = new MusicQueueRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final ud3 f11294a;

    public /* synthetic */ np2(int i, ud3 ud3Var) {
        if (1 == (i & 1)) {
            this.f11294a = ud3Var;
        } else {
            u30.m10260U(i, 1, mp2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof np2) && nz1.m7903b(this.f11294a, ((np2) obj).f11294a);
    }

    public final int hashCode() {
        return this.f11294a.hashCode();
    }

    public final String toString() {
        return "Content(playlistPanelRenderer=" + this.f11294a + ")";
    }
}
