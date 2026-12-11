package p000;

import com.music.innertube.models.Tabs$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class hc4 {
    public static final Tabs$Companion Companion = new Tabs$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f6500b = {tx3.m10190r(i62.f6985a, new ep3(17))};

    /* JADX INFO: renamed from: a */
    public final List f6501a;

    public /* synthetic */ hc4(int i, List list) {
        if (1 == (i & 1)) {
            this.f6501a = list;
        } else {
            u30.m10260U(i, 1, ac4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hc4) && nz1.m7903b(this.f6501a, ((hc4) obj).f6501a);
    }

    public final int hashCode() {
        return this.f6501a.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Tabs(tabs=", ")", this.f6501a);
    }
}
