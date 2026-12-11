package p000;

import com.music.innertube.models.SubscriptionButton$SubscribeButtonRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class s84 {
    public static final SubscriptionButton$SubscribeButtonRenderer$Companion Companion = new SubscriptionButton$SubscribeButtonRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final boolean f15244a;

    /* JADX INFO: renamed from: b */
    public final String f15245b;

    /* JADX INFO: renamed from: c */
    public final wr3 f15246c;

    /* JADX INFO: renamed from: d */
    public final wr3 f15247d;

    public /* synthetic */ s84(int i, boolean z, String str, wr3 wr3Var, wr3 wr3Var2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, r84.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15244a = z;
        this.f15245b = str;
        if ((i & 4) == 0) {
            this.f15246c = null;
        } else {
            this.f15246c = wr3Var;
        }
        if ((i & 8) == 0) {
            this.f15247d = null;
        } else {
            this.f15247d = wr3Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s84)) {
            return false;
        }
        s84 s84Var = (s84) obj;
        return this.f15244a == s84Var.f15244a && nz1.m7903b(this.f15245b, s84Var.f15245b) && nz1.m7903b(this.f15246c, s84Var.f15246c) && nz1.m7903b(this.f15247d, s84Var.f15247d);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(Boolean.hashCode(this.f15244a) * 31, 31, this.f15245b);
        wr3 wr3Var = this.f15246c;
        int iHashCode = (iM1367f + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        wr3 wr3Var2 = this.f15247d;
        return iHashCode + (wr3Var2 != null ? wr3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "SubscribeButtonRenderer(subscribed=" + this.f15244a + ", channelId=" + this.f15245b + ", longSubscriberCountText=" + this.f15246c + ", shortSubscriberCountText=" + this.f15247d + ")";
    }
}
