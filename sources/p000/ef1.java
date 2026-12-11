package p000;

import com.music.innertube.models.GridRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ef1 {
    public static final GridRenderer$Companion Companion = new GridRenderer$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f4296d;

    /* JADX INFO: renamed from: a */
    public final bf1 f4297a;

    /* JADX INFO: renamed from: b */
    public final List f4298b;

    /* JADX INFO: renamed from: c */
    public final List f4299c;

    static {
        cb1 cb1Var = new cb1(7);
        i62 i62Var = i62.f6985a;
        f4296d = new w52[]{null, tx3.m10190r(i62Var, cb1Var), tx3.m10190r(i62Var, new cb1(8))};
    }

    public /* synthetic */ ef1(int i, bf1 bf1Var, List list, List list2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, xe1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4297a = bf1Var;
        this.f4298b = list;
        this.f4299c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef1)) {
            return false;
        }
        ef1 ef1Var = (ef1) obj;
        return nz1.m7903b(this.f4297a, ef1Var.f4297a) && nz1.m7903b(this.f4298b, ef1Var.f4298b) && nz1.m7903b(this.f4299c, ef1Var.f4299c);
    }

    public final int hashCode() {
        bf1 bf1Var = this.f4297a;
        int iM7627c = n32.m7627c(this.f4298b, (bf1Var == null ? 0 : bf1Var.hashCode()) * 31, 31);
        List list = this.f4299c;
        return iM7627c + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "GridRenderer(header=" + this.f4297a + ", items=" + this.f4298b + ", continuations=" + this.f4299c + ")";
    }
}
