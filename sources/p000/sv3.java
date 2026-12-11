package p000;

import com.music.innertube.models.SectionListRenderer$Header$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sv3 {
    public static final SectionListRenderer$Header$Companion Companion = new SectionListRenderer$Header$Companion();

    /* JADX INFO: renamed from: a */
    public final rv3 f15713a;

    public /* synthetic */ sv3(int i, rv3 rv3Var) {
        if (1 == (i & 1)) {
            this.f15713a = rv3Var;
        } else {
            u30.m10260U(i, 1, lv3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sv3) && nz1.m7903b(this.f15713a, ((sv3) obj).f15713a);
    }

    public final int hashCode() {
        rv3 rv3Var = this.f15713a;
        if (rv3Var == null) {
            return 0;
        }
        return rv3Var.f15039a.hashCode();
    }

    public final String toString() {
        return "Header(chipCloudRenderer=" + this.f15713a + ")";
    }
}
