package p000;

import com.music.innertube.models.SectionListRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class tv3 {
    public static final SectionListRenderer$Companion Companion = new SectionListRenderer$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f16523d;

    /* JADX INFO: renamed from: a */
    public final sv3 f16524a;

    /* JADX INFO: renamed from: b */
    public final List f16525b;

    /* JADX INFO: renamed from: c */
    public final List f16526c;

    static {
        ep3 ep3Var = new ep3(6);
        i62 i62Var = i62.f6985a;
        f16523d = new w52[]{null, tx3.m10190r(i62Var, ep3Var), tx3.m10190r(i62Var, new ep3(7))};
    }

    public /* synthetic */ tv3(int i, sv3 sv3Var, List list, List list2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, iv3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16524a = sv3Var;
        this.f16525b = list;
        this.f16526c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv3)) {
            return false;
        }
        tv3 tv3Var = (tv3) obj;
        return nz1.m7903b(this.f16524a, tv3Var.f16524a) && nz1.m7903b(this.f16525b, tv3Var.f16525b) && nz1.m7903b(this.f16526c, tv3Var.f16526c);
    }

    public final int hashCode() {
        sv3 sv3Var = this.f16524a;
        int iHashCode = (sv3Var == null ? 0 : sv3Var.hashCode()) * 31;
        List list = this.f16525b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f16526c;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "SectionListRenderer(header=" + this.f16524a + ", contents=" + this.f16525b + ", continuations=" + this.f16526c + ")";
    }
}
