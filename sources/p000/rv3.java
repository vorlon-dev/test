package p000;

import com.music.innertube.models.SectionListRenderer$Header$ChipCloudRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rv3 {
    public static final SectionListRenderer$Header$ChipCloudRenderer$Companion Companion = new SectionListRenderer$Header$ChipCloudRenderer$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f15038b = {tx3.m10190r(i62.f6985a, new ep3(8))};

    /* JADX INFO: renamed from: a */
    public final List f15039a;

    public /* synthetic */ rv3(int i, List list) {
        if (1 == (i & 1)) {
            this.f15039a = list;
        } else {
            u30.m10260U(i, 1, mv3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rv3) && nz1.m7903b(this.f15039a, ((rv3) obj).f15039a);
    }

    public final int hashCode() {
        return this.f15039a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("ChipCloudRenderer(chips=", ")", this.f15039a);
    }
}
