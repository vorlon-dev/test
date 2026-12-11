package p000;

import com.music.innertube.models.ContinuationItemRenderer$ContinuationEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class j90 {
    public static final ContinuationItemRenderer$ContinuationEndpoint$Companion Companion = new ContinuationItemRenderer$ContinuationEndpoint$Companion();

    /* JADX INFO: renamed from: a */
    public final h90 f8278a;

    public /* synthetic */ j90(int i, h90 h90Var) {
        if (1 == (i & 1)) {
            this.f8278a = h90Var;
        } else {
            u30.m10260U(i, 1, d90.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j90) && nz1.m7903b(this.f8278a, ((j90) obj).f8278a);
    }

    public final int hashCode() {
        h90 h90Var = this.f8278a;
        if (h90Var == null) {
            return 0;
        }
        return h90Var.hashCode();
    }

    public final String toString() {
        return "ContinuationEndpoint(continuationCommand=" + this.f8278a + ")";
    }
}
