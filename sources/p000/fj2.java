package p000;

import com.music.innertube.models.Menu$MenuRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class fj2 {
    public static final Menu$MenuRenderer$Companion Companion = new Menu$MenuRenderer$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f5083c;

    /* JADX INFO: renamed from: a */
    public final List f5084a;

    /* JADX INFO: renamed from: b */
    public final List f5085b;

    static {
        cb1 cb1Var = new cb1(25);
        i62 i62Var = i62.f6985a;
        f5083c = new w52[]{tx3.m10190r(i62Var, cb1Var), tx3.m10190r(i62Var, new cb1(26))};
    }

    public /* synthetic */ fj2(List list, int i, List list2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, si2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5084a = list;
        this.f5085b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj2)) {
            return false;
        }
        fj2 fj2Var = (fj2) obj;
        return nz1.m7903b(this.f5084a, fj2Var.f5084a) && nz1.m7903b(this.f5085b, fj2Var.f5085b);
    }

    public final int hashCode() {
        List list = this.f5084a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.f5085b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "MenuRenderer(items=" + this.f5084a + ", topLevelButtons=" + this.f5085b + ")";
    }
}
