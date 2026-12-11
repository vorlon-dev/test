package p000;

import com.music.innertube.models.response.C1086xec641bc;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class uu3 {
    public static final C1086xec641bc Companion = new C1086xec641bc();

    /* JADX INFO: renamed from: c */
    public static final w52[] f17252c;

    /* JADX INFO: renamed from: a */
    public final List f17253a;

    /* JADX INFO: renamed from: b */
    public final List f17254b;

    static {
        ep3 ep3Var = new ep3(3);
        i62 i62Var = i62.f6985a;
        f17252c = new w52[]{tx3.m10190r(i62Var, ep3Var), tx3.m10190r(i62Var, new ep3(4))};
    }

    public /* synthetic */ uu3(List list, int i, List list2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, ru3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f17253a = list;
        this.f17254b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uu3)) {
            return false;
        }
        uu3 uu3Var = (uu3) obj;
        return nz1.m7903b(this.f17253a, uu3Var.f17253a) && nz1.m7903b(this.f17254b, uu3Var.f17254b);
    }

    public final int hashCode() {
        int iHashCode = this.f17253a.hashCode() * 31;
        List list = this.f17254b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "MusicShelfContinuation(contents=" + this.f17253a + ", continuations=" + this.f17254b + ")";
    }
}
