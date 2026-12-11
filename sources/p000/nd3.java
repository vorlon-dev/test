package p000;

import com.music.innertube.models.body.PlaylistDeleteBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class nd3 {
    public static final PlaylistDeleteBody$Companion Companion = new PlaylistDeleteBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f11106a;

    /* JADX INFO: renamed from: b */
    public final String f11107b;

    public /* synthetic */ nd3(int i, n80 n80Var, String str) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, md3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11106a = n80Var;
        this.f11107b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd3)) {
            return false;
        }
        nd3 nd3Var = (nd3) obj;
        return nz1.m7903b(this.f11106a, nd3Var.f11106a) && nz1.m7903b(this.f11107b, nd3Var.f11107b);
    }

    public final int hashCode() {
        return this.f11107b.hashCode() + (this.f11106a.hashCode() * 31);
    }

    public final String toString() {
        return "PlaylistDeleteBody(context=" + this.f11106a + ", playlistId=" + this.f11107b + ")";
    }
}
