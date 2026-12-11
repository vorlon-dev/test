package p000;

import com.music.innertube.models.C1032x7cb0d6cb;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sz4 {
    public static final C1032x7cb0d6cb Companion = new C1032x7cb0d6cb();

    /* JADX INFO: renamed from: b */
    public static final w52[] f15774b = {tx3.m10190r(i62.f6985a, new lr4(4))};

    /* JADX INFO: renamed from: a */
    public final List f15775a;

    public /* synthetic */ sz4(int i, List list) {
        if ((i & 1) == 0) {
            this.f15775a = null;
        } else {
            this.f15775a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sz4) && nz1.m7903b(this.f15775a, ((sz4) obj).f15775a);
    }

    public final int hashCode() {
        List list = this.f15775a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Title(runs=", ")", this.f15775a);
    }
}
