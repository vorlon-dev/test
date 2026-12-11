package p000;

import com.music.innertube.models.ContinuationItemRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class l90 {
    public static final ContinuationItemRenderer$Companion Companion = new ContinuationItemRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final j90 f9739a;

    public /* synthetic */ l90(int i, j90 j90Var) {
        if (1 == (i & 1)) {
            this.f9739a = j90Var;
        } else {
            u30.m10260U(i, 1, b90.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l90) && nz1.m7903b(this.f9739a, ((l90) obj).f9739a);
    }

    public final int hashCode() {
        j90 j90Var = this.f9739a;
        if (j90Var == null) {
            return 0;
        }
        return j90Var.hashCode();
    }

    public final String toString() {
        return "ContinuationItemRenderer(continuationEndpoint=" + this.f9739a + ")";
    }
}
