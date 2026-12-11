package p000;

import com.music.innertube.models.TasteSignals$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sc4 {
    public static final TasteSignals$Companion Companion = new TasteSignals$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f15355d;

    /* JADX INFO: renamed from: a */
    public final String f15356a;

    /* JADX INFO: renamed from: b */
    public final List f15357b;

    /* JADX INFO: renamed from: c */
    public final List f15358c;

    static {
        ep3 ep3Var = new ep3(18);
        i62 i62Var = i62.f6985a;
        f15355d = new w52[]{null, tx3.m10190r(i62Var, ep3Var), tx3.m10190r(i62Var, new ep3(19))};
    }

    public /* synthetic */ sc4(int i, String str, List list, List list2) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, rc4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15356a = str;
        int i2 = i & 2;
        mr0 mr0Var = mr0.f10746a;
        if (i2 == 0) {
            this.f15357b = mr0Var;
        } else {
            this.f15357b = list;
        }
        if ((i & 4) == 0) {
            this.f15358c = mr0Var;
        } else {
            this.f15358c = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc4)) {
            return false;
        }
        sc4 sc4Var = (sc4) obj;
        return nz1.m7903b(this.f15356a, sc4Var.f15356a) && nz1.m7903b(this.f15357b, sc4Var.f15357b) && nz1.m7903b(this.f15358c, sc4Var.f15358c);
    }

    public final int hashCode() {
        return this.f15358c.hashCode() + n32.m7627c(this.f15357b, this.f15356a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TasteSignals(videoId=" + this.f15356a + ", genres=" + this.f15357b + ", moodTags=" + this.f15358c + ")";
    }
}
