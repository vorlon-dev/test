package p000;

import com.music.innertube.models.response.C1066x31a4b0ec;
import java.util.List;

/* JADX INFO: renamed from: fr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1451fr {
    public static final C1066x31a4b0ec Companion = new C1066x31a4b0ec();

    /* JADX INFO: renamed from: c */
    public static final w52[] f5335c;

    /* JADX INFO: renamed from: a */
    public final List f5336a;

    /* JADX INFO: renamed from: b */
    public final List f5337b;

    static {
        C2686q2 c2686q2 = new C2686q2(10);
        i62 i62Var = i62.f6985a;
        f5335c = new w52[]{tx3.m10190r(i62Var, c2686q2), tx3.m10190r(i62Var, new C2686q2(11))};
    }

    public /* synthetic */ C1451fr(List list, int i, List list2) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C1398er.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5336a = (i & 1) == 0 ? mr0.f10746a : list;
        this.f5337b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1451fr)) {
            return false;
        }
        C1451fr c1451fr = (C1451fr) obj;
        return nz1.m7903b(this.f5336a, c1451fr.f5336a) && nz1.m7903b(this.f5337b, c1451fr.f5337b);
    }

    public final int hashCode() {
        int iHashCode = this.f5336a.hashCode() * 31;
        List list = this.f5337b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "MusicPlaylistShelfContinuation(contents=" + this.f5336a + ", continuations=" + this.f5337b + ")";
    }
}
