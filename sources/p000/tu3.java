package p000;

import com.music.innertube.models.response.C1087x8b94b31;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class tu3 {
    public static final C1087x8b94b31 Companion = new C1087x8b94b31();

    /* JADX INFO: renamed from: a */
    public final oq2 f16503a;

    public /* synthetic */ tu3(int i, oq2 oq2Var) {
        if (1 == (i & 1)) {
            this.f16503a = oq2Var;
        } else {
            u30.m10260U(i, 1, su3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tu3) && nz1.m7903b(this.f16503a, ((tu3) obj).f16503a);
    }

    public final int hashCode() {
        return this.f16503a.hashCode();
    }

    public final String toString() {
        return "Content(musicResponsiveListItemRenderer=" + this.f16503a + ")";
    }
}
