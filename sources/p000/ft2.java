package p000;

import com.music.innertube.models.response.C1082x31f01ac8;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ft2 {
    public static final C1082x31f01ac8 Companion = new C1082x31f01ac8();

    /* JADX INFO: renamed from: b */
    public static final w52[] f5395b = {tx3.m10190r(i62.f6985a, new dn2(16))};

    /* JADX INFO: renamed from: a */
    public final List f5396a;

    public /* synthetic */ ft2(int i, List list) {
        if (1 == (i & 1)) {
            this.f5396a = list;
        } else {
            u30.m10260U(i, 1, et2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ft2) && nz1.m7903b(this.f5396a, ((ft2) obj).f5396a);
    }

    public final int hashCode() {
        return this.f5396a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("WatchNextTabbedResultsRenderer(tabs=", ")", this.f5396a);
    }
}
