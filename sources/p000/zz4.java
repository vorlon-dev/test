package p000;

import com.music.innertube.models.C1030x224b3677;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class zz4 {
    public static final C1030x224b3677 Companion = new C1030x224b3677();

    /* JADX INFO: renamed from: a */
    public final sz4 f20867a;

    /* JADX INFO: renamed from: b */
    public final yz4 f20868b;

    /* JADX INFO: renamed from: c */
    public final oz4 f20869c;

    public /* synthetic */ zz4(int i, sz4 sz4Var, yz4 yz4Var, oz4 oz4Var) {
        if ((i & 1) == 0) {
            this.f20867a = null;
        } else {
            this.f20867a = sz4Var;
        }
        if ((i & 2) == 0) {
            this.f20868b = null;
        } else {
            this.f20868b = yz4Var;
        }
        if ((i & 4) == 0) {
            this.f20869c = null;
        } else {
            this.f20869c = oz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz4)) {
            return false;
        }
        zz4 zz4Var = (zz4) obj;
        return nz1.m7903b(this.f20867a, zz4Var.f20867a) && nz1.m7903b(this.f20868b, zz4Var.f20868b) && nz1.m7903b(this.f20869c, zz4Var.f20869c);
    }

    public final int hashCode() {
        sz4 sz4Var = this.f20867a;
        int iHashCode = (sz4Var == null ? 0 : sz4Var.hashCode()) * 31;
        yz4 yz4Var = this.f20868b;
        int iHashCode2 = (iHashCode + (yz4Var == null ? 0 : yz4Var.hashCode())) * 31;
        oz4 oz4Var = this.f20869c;
        return iHashCode2 + (oz4Var != null ? oz4Var.hashCode() : 0);
    }

    public final String toString() {
        return "VideoPrimaryInfoRenderer(title=" + this.f20867a + ", viewCount=" + this.f20868b + ", dateText=" + this.f20869c + ")";
    }
}
