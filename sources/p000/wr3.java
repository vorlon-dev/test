package p000;

import com.music.innertube.models.Runs$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wr3 {
    public static final Runs$Companion Companion = new Runs$Companion();

    /* JADX INFO: renamed from: b */
    public static final w52[] f18514b = {tx3.m10190r(i62.f6985a, new ep3(1))};

    /* JADX INFO: renamed from: a */
    public final List f18515a;

    public /* synthetic */ wr3(int i, List list) {
        if (1 == (i & 1)) {
            this.f18515a = list;
        } else {
            u30.m10260U(i, 1, vr3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wr3) && nz1.m7903b(this.f18515a, ((wr3) obj).f18515a);
    }

    public final int hashCode() {
        List list = this.f18515a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Runs(runs=", ")", this.f18515a);
    }
}
