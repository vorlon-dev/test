package p000;

import com.music.innertube.models.response.ContinuationResponse$ResponseAction$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class r90 {
    public static final ContinuationResponse$ResponseAction$Companion Companion = new ContinuationResponse$ResponseAction$Companion();

    /* JADX INFO: renamed from: a */
    public final p90 f14660a;

    public /* synthetic */ r90(int i, p90 p90Var) {
        if (1 == (i & 1)) {
            this.f14660a = p90Var;
        } else {
            u30.m10260U(i, 1, q90.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r90) && nz1.m7903b(this.f14660a, ((r90) obj).f14660a);
    }

    public final int hashCode() {
        p90 p90Var = this.f14660a;
        if (p90Var == null) {
            return 0;
        }
        return p90Var.hashCode();
    }

    public final String toString() {
        return "ResponseAction(appendContinuationItemsAction=" + this.f14660a + ")";
    }
}
