package p000;

import com.music.innertube.models.response.C1067xe928f008;
import java.util.List;

/* JADX INFO: renamed from: hr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1542hr {
    public static final C1067xe928f008 Companion = new C1067xe928f008();

    /* JADX INFO: renamed from: c */
    public static final w52[] f6750c;

    /* JADX INFO: renamed from: a */
    public final List f6751a;

    /* JADX INFO: renamed from: b */
    public final List f6752b;

    static {
        C2686q2 c2686q2 = new C2686q2(12);
        i62 i62Var = i62.f6985a;
        f6750c = new w52[]{tx3.m10190r(i62Var, c2686q2), tx3.m10190r(i62Var, new C2686q2(13))};
    }

    public /* synthetic */ C1542hr(List list, int i, List list2) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C1493gr.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6751a = (i & 1) == 0 ? mr0.f10746a : list;
        this.f6752b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1542hr)) {
            return false;
        }
        C1542hr c1542hr = (C1542hr) obj;
        return nz1.m7903b(this.f6751a, c1542hr.f6751a) && nz1.m7903b(this.f6752b, c1542hr.f6752b);
    }

    public final int hashCode() {
        int iHashCode = this.f6751a.hashCode() * 31;
        List list = this.f6752b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "SectionListContinuation(contents=" + this.f6751a + ", continuations=" + this.f6752b + ")";
    }
}
