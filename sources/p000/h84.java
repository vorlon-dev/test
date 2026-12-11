package p000;

import com.music.innertube.models.body.SubscribeBody$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class h84 {
    public static final SubscribeBody$Companion Companion = new SubscribeBody$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f6416c = {tx3.m10190r(i62.f6985a, new ep3(16)), null};

    /* JADX INFO: renamed from: a */
    public final List f6417a;

    /* JADX INFO: renamed from: b */
    public final n80 f6418b;

    public /* synthetic */ h84(int i, List list, n80 n80Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, g84.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6417a = list;
        this.f6418b = n80Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h84)) {
            return false;
        }
        h84 h84Var = (h84) obj;
        return nz1.m7903b(this.f6417a, h84Var.f6417a) && nz1.m7903b(this.f6418b, h84Var.f6418b);
    }

    public final int hashCode() {
        return this.f6418b.hashCode() + (this.f6417a.hashCode() * 31);
    }

    public final String toString() {
        return "SubscribeBody(channelIds=" + this.f6417a + ", context=" + this.f6418b + ")";
    }
}
