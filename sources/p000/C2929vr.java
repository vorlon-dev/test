package p000;

import com.music.innertube.models.response.BrowseResponse$Header$MusicThumbnail$Companion;

/* JADX INFO: renamed from: vr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2929vr {
    public static final BrowseResponse$Header$MusicThumbnail$Companion Companion = new BrowseResponse$Header$MusicThumbnail$Companion();

    /* JADX INFO: renamed from: a */
    public final String f17836a;

    public /* synthetic */ C2929vr(int i, String str) {
        if (1 == (i & 1)) {
            this.f17836a = str;
        } else {
            u30.m10260U(i, 1, C2883ur.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2929vr) && nz1.m7903b(this.f17836a, ((C2929vr) obj).f17836a);
    }

    public final int hashCode() {
        String str = this.f17836a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("MusicThumbnail(url=", this.f17836a, ")");
    }
}
