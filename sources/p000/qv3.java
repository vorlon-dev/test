package p000;

import com.music.innertube.models.SectionListRenderer$Header$ChipCloudRenderer$Chip$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class qv3 {
    public static final SectionListRenderer$Header$ChipCloudRenderer$Chip$Companion Companion = new SectionListRenderer$Header$ChipCloudRenderer$Chip$Companion();

    /* JADX INFO: renamed from: a */
    public final pv3 f14418a;

    public /* synthetic */ qv3(int i, pv3 pv3Var) {
        if (1 == (i & 1)) {
            this.f14418a = pv3Var;
        } else {
            u30.m10260U(i, 1, nv3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qv3) && nz1.m7903b(this.f14418a, ((qv3) obj).f14418a);
    }

    public final int hashCode() {
        return this.f14418a.hashCode();
    }

    public final String toString() {
        return "Chip(chipCloudChipRenderer=" + this.f14418a + ")";
    }
}
