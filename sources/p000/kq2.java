package p000;

import com.music.innertube.models.C1015xd24184dc;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class kq2 {
    public static final C1015xd24184dc Companion = new C1015xd24184dc();

    /* JADX INFO: renamed from: a */
    public final jq2 f9407a;

    public /* synthetic */ kq2(int i, jq2 jq2Var) {
        if (1 == (i & 1)) {
            this.f9407a = jq2Var;
        } else {
            u30.m10260U(i, 1, fq2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kq2) && nz1.m7903b(this.f9407a, ((kq2) obj).f9407a);
    }

    public final int hashCode() {
        return this.f9407a.f8621a.hashCode();
    }

    public final String toString() {
        return "MusicItemThumbnailOverlayRenderer(content=" + this.f9407a + ")";
    }
}
