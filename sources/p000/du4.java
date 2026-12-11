package p000;

import com.music.innertube.models.C1021xc11c928b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class du4 {
    public static final C1021xc11c928b Companion = new C1021xc11c928b();

    /* JADX INFO: renamed from: a */
    public final String f3916a;

    public /* synthetic */ du4(int i, String str) {
        if (1 == (i & 1)) {
            this.f3916a = str;
        } else {
            u30.m10260U(i, 1, cu4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof du4) && nz1.m7903b(this.f3916a, ((du4) obj).f3916a);
    }

    public final int hashCode() {
        return this.f3916a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("WatchEndpointMusicConfig(musicVideoType=", this.f3916a, ")");
    }
}
