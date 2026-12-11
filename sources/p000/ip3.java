package p000;

import com.music.innertube.models.ResponseContext$ServiceTrackingParam$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ip3 {
    public static final ResponseContext$ServiceTrackingParam$Companion Companion = new ResponseContext$ServiceTrackingParam$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f7456c = {tx3.m10190r(i62.f6985a, new ep3(0)), null};

    /* JADX INFO: renamed from: a */
    public final List f7457a;

    /* JADX INFO: renamed from: b */
    public final String f7458b;

    public /* synthetic */ ip3(String str, int i, List list) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, fp3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7457a = list;
        this.f7458b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ip3)) {
            return false;
        }
        ip3 ip3Var = (ip3) obj;
        return nz1.m7903b(this.f7457a, ip3Var.f7457a) && nz1.m7903b(this.f7458b, ip3Var.f7458b);
    }

    public final int hashCode() {
        return this.f7458b.hashCode() + (this.f7457a.hashCode() * 31);
    }

    public final String toString() {
        return "ServiceTrackingParam(params=" + this.f7457a + ", service=" + this.f7458b + ")";
    }
}
