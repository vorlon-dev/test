package p000;

import com.music.innertube.models.response.AddItemYouTubePlaylistResponse$Companion;
import java.util.List;

/* JADX INFO: renamed from: d7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1303d7 {
    public static final AddItemYouTubePlaylistResponse$Companion Companion = new AddItemYouTubePlaylistResponse$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f3487c = {null, tx3.m10190r(i62.f6985a, new C2686q2(3))};

    /* JADX INFO: renamed from: a */
    public final String f3488a;

    /* JADX INFO: renamed from: b */
    public final List f3489b;

    public /* synthetic */ C1303d7(String str, int i, List list) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, C3035y6.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3488a = str;
        this.f3489b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1303d7)) {
            return false;
        }
        C1303d7 c1303d7 = (C1303d7) obj;
        return nz1.m7903b(this.f3488a, c1303d7.f3488a) && nz1.m7903b(this.f3489b, c1303d7.f3489b);
    }

    public final int hashCode() {
        return this.f3489b.hashCode() + (this.f3488a.hashCode() * 31);
    }

    public final String toString() {
        return "AddItemYouTubePlaylistResponse(status=" + this.f3488a + ", playlistEditResults=" + this.f3489b + ")";
    }
}
