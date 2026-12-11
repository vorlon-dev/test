package p000;

import com.music.innertube.models.ItemSectionRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class m02 {
    public static final ItemSectionRenderer$Companion Companion = new ItemSectionRenderer$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f10289b = {tx3.m10190r(i62.f6985a, new cb1(17))};

    /* JADX INFO: renamed from: a */
    public final List f10290a;

    public /* synthetic */ m02(int i, List list) {
        if (1 == (i & 1)) {
            this.f10290a = list;
        } else {
            u30.m10260U(i, 1, j02.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m02) && nz1.m7903b(this.f10290a, ((m02) obj).f10290a);
    }

    public final int hashCode() {
        List list = this.f10290a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("ItemSectionRenderer(contents=", ")", this.f10290a);
    }
}
