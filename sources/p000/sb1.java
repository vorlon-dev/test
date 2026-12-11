package p000;

import com.music.innertube.models.body.GetQueueBody$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sb1 {
    public static final GetQueueBody$Companion Companion = new GetQueueBody$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f15319d = {null, tx3.m10190r(i62.f6985a, new cb1(1)), null};

    /* JADX INFO: renamed from: a */
    public final n80 f15320a;

    /* JADX INFO: renamed from: b */
    public final List f15321b;

    /* JADX INFO: renamed from: c */
    public final String f15322c;

    public /* synthetic */ sb1(int i, n80 n80Var, String str, List list) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, rb1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15320a = n80Var;
        this.f15321b = list;
        this.f15322c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb1)) {
            return false;
        }
        sb1 sb1Var = (sb1) obj;
        return nz1.m7903b(this.f15320a, sb1Var.f15320a) && nz1.m7903b(this.f15321b, sb1Var.f15321b) && nz1.m7903b(this.f15322c, sb1Var.f15322c);
    }

    public final int hashCode() {
        int iHashCode = this.f15320a.hashCode() * 31;
        List list = this.f15321b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f15322c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetQueueBody(context=");
        sb.append(this.f15320a);
        sb.append(", videoIds=");
        sb.append(this.f15321b);
        sb.append(", playlistId=");
        return vc4.m10665r(sb, this.f15322c, ")");
    }
}
