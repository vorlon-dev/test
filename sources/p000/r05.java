package p000;

import com.music.innertube.models.C1023x52a87ac0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class r05 {
    public static final C1023x52a87ac0 Companion = new C1023x52a87ac0();

    /* JADX INFO: renamed from: b */
    public static final w52[] f14504b = {tx3.m10190r(i62.f6985a, new lr4(2))};

    /* JADX INFO: renamed from: a */
    public final List f14505a;

    public /* synthetic */ r05(int i, List list) {
        if ((i & 1) == 0) {
            this.f14505a = null;
        } else {
            this.f14505a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r05) && nz1.m7903b(this.f14505a, ((r05) obj).f14505a);
    }

    public final int hashCode() {
        List list = this.f14505a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return ba0.m1376o("Results(content=", ")", this.f14505a);
    }
}
