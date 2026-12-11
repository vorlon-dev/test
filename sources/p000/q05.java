package p000;

import com.music.innertube.models.C1024xd8644035;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class q05 {
    public static final C1024xd8644035 Companion = new C1024xd8644035();

    /* JADX INFO: renamed from: a */
    public final zz4 f13794a;

    /* JADX INFO: renamed from: b */
    public final p05 f13795b;

    /* JADX INFO: renamed from: c */
    public final lz4 f13796c;

    /* JADX INFO: renamed from: d */
    public final jz4 f13797d;

    public /* synthetic */ q05(int i, zz4 zz4Var, p05 p05Var, lz4 lz4Var, jz4 jz4Var) {
        if ((i & 1) == 0) {
            this.f13794a = null;
        } else {
            this.f13794a = zz4Var;
        }
        if ((i & 2) == 0) {
            this.f13795b = null;
        } else {
            this.f13795b = p05Var;
        }
        if ((i & 4) == 0) {
            this.f13796c = null;
        } else {
            this.f13796c = lz4Var;
        }
        if ((i & 8) == 0) {
            this.f13797d = null;
        } else {
            this.f13797d = jz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q05)) {
            return false;
        }
        q05 q05Var = (q05) obj;
        return nz1.m7903b(this.f13794a, q05Var.f13794a) && nz1.m7903b(this.f13795b, q05Var.f13795b) && nz1.m7903b(this.f13796c, q05Var.f13796c) && nz1.m7903b(this.f13797d, q05Var.f13797d);
    }

    public final int hashCode() {
        zz4 zz4Var = this.f13794a;
        int iHashCode = (zz4Var == null ? 0 : zz4Var.hashCode()) * 31;
        p05 p05Var = this.f13795b;
        int iHashCode2 = (iHashCode + (p05Var == null ? 0 : p05Var.hashCode())) * 31;
        lz4 lz4Var = this.f13796c;
        int iHashCode3 = (iHashCode2 + (lz4Var == null ? 0 : lz4Var.hashCode())) * 31;
        jz4 jz4Var = this.f13797d;
        return iHashCode3 + (jz4Var != null ? jz4Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(videoPrimaryInfoRenderer=" + this.f13794a + ", videoSecondaryInfoRenderer=" + this.f13795b + ", itemSectionRenderer=" + this.f13796c + ", continuationItemRenderer=" + this.f13797d + ")";
    }
}
