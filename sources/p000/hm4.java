package p000;

import com.music.innertube.models.TwoColumnBrowseResultsRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class hm4 {
    public static final TwoColumnBrowseResultsRenderer$Companion Companion = new TwoColumnBrowseResultsRenderer$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f6711c = {null, tx3.m10190r(i62.f6985a, new ep3(21))};

    /* JADX INFO: renamed from: a */
    public final cm4 f6712a;

    /* JADX INFO: renamed from: b */
    public final List f6713b;

    public /* synthetic */ hm4(int i, cm4 cm4Var, List list) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, am4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6712a = cm4Var;
        this.f6713b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm4)) {
            return false;
        }
        hm4 hm4Var = (hm4) obj;
        return nz1.m7903b(this.f6712a, hm4Var.f6712a) && nz1.m7903b(this.f6713b, hm4Var.f6713b);
    }

    public final int hashCode() {
        cm4 cm4Var = this.f6712a;
        int iHashCode = (cm4Var == null ? 0 : cm4Var.hashCode()) * 31;
        List list = this.f6713b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "TwoColumnBrowseResultsRenderer(secondaryContents=" + this.f6712a + ", tabs=" + this.f6713b + ")";
    }
}
