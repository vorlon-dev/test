package p000;

import com.music.innertube.models.response.C1085x5f80fe2f;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class pt2 {
    public static final C1085x5f80fe2f Companion = new C1085x5f80fe2f();

    /* JADX INFO: renamed from: b */
    public static final w52[] f13667b = {tx3.m10190r(i62.f6985a, new dn2(17))};

    /* JADX INFO: renamed from: a */
    public final List f13668a;

    public /* synthetic */ pt2(int i, List list) {
        if ((i & 1) == 0) {
            this.f13668a = null;
        } else {
            this.f13668a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pt2) && nz1.m7903b(this.f13668a, ((pt2) obj).f13668a);
    }

    public final int hashCode() {
        List list = this.f13668a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("SectionListRenderer(contents=", ")", this.f13668a);
    }
}
