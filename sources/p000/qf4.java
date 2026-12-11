package p000;

import com.music.innertube.models.ToggledServiceEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class qf4 extends yr0 {
    public static final ToggledServiceEndpoint$Companion Companion = new ToggledServiceEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public ux0 f14129b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qf4) && nz1.m7903b(this.f14129b, ((qf4) obj).f14129b);
    }

    public final int hashCode() {
        ux0 ux0Var = this.f14129b;
        if (ux0Var == null) {
            return 0;
        }
        return ux0Var.f17327b.hashCode();
    }

    public final String toString() {
        return "ToggledServiceEndpoint(feedbackEndpoint=" + this.f14129b + ")";
    }
}
