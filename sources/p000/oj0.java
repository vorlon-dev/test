package p000;

import com.music.innertube.models.DefaultServiceEndpoint$SubscribeEndpoint$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class oj0 extends yr0 {
    public static final DefaultServiceEndpoint$SubscribeEndpoint$Companion Companion = new DefaultServiceEndpoint$SubscribeEndpoint$Companion();

    /* JADX INFO: renamed from: d */
    public static final w52[] f11863d = {tx3.m10190r(i62.f6985a, new v90(9)), null};

    /* JADX INFO: renamed from: b */
    public final List f11864b;

    /* JADX INFO: renamed from: c */
    public final String f11865c;

    public /* synthetic */ oj0(String str, int i, List list) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, nj0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11864b = list;
        if ((i & 2) == 0) {
            this.f11865c = null;
        } else {
            this.f11865c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oj0)) {
            return false;
        }
        oj0 oj0Var = (oj0) obj;
        return nz1.m7903b(this.f11864b, oj0Var.f11864b) && nz1.m7903b(this.f11865c, oj0Var.f11865c);
    }

    public final int hashCode() {
        int iHashCode = this.f11864b.hashCode() * 31;
        String str = this.f11865c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "SubscribeEndpoint(channelIds=" + this.f11864b + ", params=" + this.f11865c + ")";
    }
}
