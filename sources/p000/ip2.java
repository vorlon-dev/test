package p000;

import com.music.innertube.models.MusicPlaylistEditHeaderRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ip2 {
    public static final MusicPlaylistEditHeaderRenderer$Companion Companion = new MusicPlaylistEditHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f7455a;

    public /* synthetic */ ip2(int i, wr3 wr3Var) {
        if (1 == (i & 1)) {
            this.f7455a = wr3Var;
        } else {
            u30.m10260U(i, 1, hp2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ip2) && nz1.m7903b(this.f7455a, ((ip2) obj).f7455a);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f7455a;
        if (wr3Var == null) {
            return 0;
        }
        return wr3Var.hashCode();
    }

    public final String toString() {
        return "MusicPlaylistEditHeaderRenderer(editTitle=" + this.f7455a + ")";
    }
}
