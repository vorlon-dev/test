package p000;

import com.music.innertube.models.C1009xd2251975;

/* JADX INFO: renamed from: vq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2928vq {
    public static final C1009xd2251975 Companion = new C1009xd2251975();

    /* JADX INFO: renamed from: a */
    public final String f17817a;

    public /* synthetic */ C2928vq(int i, String str) {
        if (1 == (i & 1)) {
            this.f17817a = str;
        } else {
            u30.m10260U(i, 1, C2882uq.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2928vq) && nz1.m7903b(this.f17817a, ((C2928vq) obj).f17817a);
    }

    public final int hashCode() {
        return this.f17817a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("BrowseEndpointContextMusicConfig(pageType=", this.f17817a, ")");
    }
}
