package p000;

import com.music.innertube.models.response.PlayerResponse$StreamingData$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class hd3 {
    public static final PlayerResponse$StreamingData$Companion Companion = new PlayerResponse$StreamingData$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f6537d;

    /* JADX INFO: renamed from: a */
    public final List f6538a;

    /* JADX INFO: renamed from: b */
    public final List f6539b;

    /* JADX INFO: renamed from: c */
    public final int f6540c;

    static {
        dn2 dn2Var = new dn2(24);
        i62 i62Var = i62.f6985a;
        f6537d = new w52[]{tx3.m10190r(i62Var, dn2Var), tx3.m10190r(i62Var, new dn2(25)), null};
    }

    public /* synthetic */ hd3(int i, List list, List list2, int i2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, cd3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6538a = list;
        this.f6539b = list2;
        this.f6540c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd3)) {
            return false;
        }
        hd3 hd3Var = (hd3) obj;
        return nz1.m7903b(this.f6538a, hd3Var.f6538a) && nz1.m7903b(this.f6539b, hd3Var.f6539b) && this.f6540c == hd3Var.f6540c;
    }

    public final int hashCode() {
        List list = this.f6538a;
        return Integer.hashCode(this.f6540c) + n32.m7627c(this.f6539b, (list == null ? 0 : list.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamingData(formats=");
        sb.append(this.f6538a);
        sb.append(", adaptiveFormats=");
        sb.append(this.f6539b);
        sb.append(", expiresInSeconds=");
        return n32.m7630f(this.f6540c, ")", sb);
    }
}
