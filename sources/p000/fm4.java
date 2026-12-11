package p000;

import com.music.innertube.models.C1020xd66a722c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class fm4 {
    public static final C1020xd66a722c Companion = new C1020xd66a722c();

    /* JADX INFO: renamed from: a */
    public final kp2 f5139a;

    /* JADX INFO: renamed from: b */
    public final sq2 f5140b;

    public /* synthetic */ fm4(int i, kp2 kp2Var, sq2 sq2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, em4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5139a = kp2Var;
        this.f5140b = sq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm4)) {
            return false;
        }
        fm4 fm4Var = (fm4) obj;
        return nz1.m7903b(this.f5139a, fm4Var.f5139a) && nz1.m7903b(this.f5140b, fm4Var.f5140b);
    }

    public final int hashCode() {
        kp2 kp2Var = this.f5139a;
        int iHashCode = (kp2Var == null ? 0 : kp2Var.hashCode()) * 31;
        sq2 sq2Var = this.f5140b;
        return iHashCode + (sq2Var != null ? sq2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(musicPlaylistShelfRenderer=" + this.f5139a + ", musicShelfRenderer=" + this.f5140b + ")";
    }
}
