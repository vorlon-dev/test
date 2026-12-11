package p000;

import com.music.innertube.models.DefaultServiceEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class pj0 extends yr0 {
    public static final DefaultServiceEndpoint$Companion Companion = new DefaultServiceEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public oj0 f13487b;

    /* JADX INFO: renamed from: c */
    public ux0 f13488c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj0)) {
            return false;
        }
        pj0 pj0Var = (pj0) obj;
        return nz1.m7903b(this.f13487b, pj0Var.f13487b) && nz1.m7903b(this.f13488c, pj0Var.f13488c);
    }

    public final int hashCode() {
        oj0 oj0Var = this.f13487b;
        int iHashCode = (oj0Var == null ? 0 : oj0Var.hashCode()) * 31;
        ux0 ux0Var = this.f13488c;
        return iHashCode + (ux0Var != null ? ux0Var.f17327b.hashCode() : 0);
    }

    public final String toString() {
        return "DefaultServiceEndpoint(subscribeEndpoint=" + this.f13487b + ", feedbackEndpoint=" + this.f13488c + ")";
    }
}
