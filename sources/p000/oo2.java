package p000;

import com.music.innertube.models.MusicCarouselShelfRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class oo2 {
    public static final MusicCarouselShelfRenderer$Companion Companion = new MusicCarouselShelfRenderer$Companion();

    /* JADX INFO: renamed from: e */
    public static final w52[] f12810e = {null, tx3.m10190r(i62.f6985a, new dn2(5)), null, null};

    /* JADX INFO: renamed from: a */
    public final no2 f12811a;

    /* JADX INFO: renamed from: b */
    public final List f12812b;

    /* JADX INFO: renamed from: c */
    public final String f12813c;

    /* JADX INFO: renamed from: d */
    public final Integer f12814d;

    public /* synthetic */ oo2(int i, no2 no2Var, List list, String str, Integer num) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, ho2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12811a = no2Var;
        this.f12812b = list;
        this.f12813c = str;
        this.f12814d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo2)) {
            return false;
        }
        oo2 oo2Var = (oo2) obj;
        return nz1.m7903b(this.f12811a, oo2Var.f12811a) && nz1.m7903b(this.f12812b, oo2Var.f12812b) && nz1.m7903b(this.f12813c, oo2Var.f12813c) && nz1.m7903b(this.f12814d, oo2Var.f12814d);
    }

    public final int hashCode() {
        no2 no2Var = this.f12811a;
        int iM1367f = ba0.m1367f(n32.m7627c(this.f12812b, (no2Var == null ? 0 : no2Var.f11287a.hashCode()) * 31, 31), 31, this.f12813c);
        Integer num = this.f12814d;
        return iM1367f + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "MusicCarouselShelfRenderer(header=" + this.f12811a + ", contents=" + this.f12812b + ", itemSize=" + this.f12813c + ", numItemsPerColumn=" + this.f12814d + ")";
    }
}
