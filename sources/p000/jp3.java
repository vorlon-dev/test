package p000;

import com.music.innertube.models.ResponseContext$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jp3 {
    public static final ResponseContext$Companion Companion = new ResponseContext$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f8603c = {null, tx3.m10190r(i62.f6985a, new dn2(29))};

    /* JADX INFO: renamed from: a */
    public final String f8604a;

    /* JADX INFO: renamed from: b */
    public final List f8605b;

    public /* synthetic */ jp3(String str, int i, List list) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, dp3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8604a = str;
        this.f8605b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp3)) {
            return false;
        }
        jp3 jp3Var = (jp3) obj;
        return nz1.m7903b(this.f8604a, jp3Var.f8604a) && nz1.m7903b(this.f8605b, jp3Var.f8605b);
    }

    public final int hashCode() {
        String str = this.f8604a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.f8605b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ResponseContext(visitorData=" + this.f8604a + ", serviceTrackingParams=" + this.f8605b + ")";
    }
}
