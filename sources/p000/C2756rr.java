package p000;

import com.music.innertube.models.response.C1069x99acda66;

/* JADX INFO: renamed from: rr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2756rr {
    public static final C1069x99acda66 Companion = new C1069x99acda66();

    /* JADX INFO: renamed from: a */
    public final wr3 f14954a;

    public /* synthetic */ C2756rr(int i, wr3 wr3Var) {
        if (1 == (i & 1)) {
            this.f14954a = wr3Var;
        } else {
            u30.m10260U(i, 1, C2713qr.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2756rr) && nz1.m7903b(this.f14954a, ((C2756rr) obj).f14954a);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f14954a;
        if (wr3Var == null) {
            return 0;
        }
        return wr3Var.hashCode();
    }

    public final String toString() {
        return "SubscribeButtonRenderer(subscriberCountWithSubscribeText=" + this.f14954a + ")";
    }
}
