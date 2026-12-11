package p000;

import com.music.innertube.models.MusicEditablePlaylistDetailHeaderRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class yo2 {
    public static final MusicEditablePlaylistDetailHeaderRenderer$Companion Companion = new MusicEditablePlaylistDetailHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final xo2 f19885a;

    /* JADX INFO: renamed from: b */
    public final vo2 f19886b;

    public /* synthetic */ yo2(int i, xo2 xo2Var, vo2 vo2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, to2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19885a = xo2Var;
        this.f19886b = vo2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo2)) {
            return false;
        }
        yo2 yo2Var = (yo2) obj;
        return nz1.m7903b(this.f19885a, yo2Var.f19885a) && nz1.m7903b(this.f19886b, yo2Var.f19886b);
    }

    public final int hashCode() {
        return this.f19886b.hashCode() + (this.f19885a.hashCode() * 31);
    }

    public final String toString() {
        return "MusicEditablePlaylistDetailHeaderRenderer(header=" + this.f19885a + ", editHeader=" + this.f19886b + ")";
    }
}
