package p000;

import com.music.innertube.models.body.C1046x6c68e18e;

/* JADX INFO: renamed from: r4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2729r4 {
    public static final C1046x6c68e18e Companion = new C1046x6c68e18e();

    /* JADX INFO: renamed from: a */
    public final String f14559a;

    /* JADX INFO: renamed from: b */
    public final String f14560b;

    public /* synthetic */ C2729r4(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, C2689q4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f14559a = str;
        this.f14560b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2729r4)) {
            return false;
        }
        C2729r4 c2729r4 = (C2729r4) obj;
        return nz1.m7903b(this.f14559a, c2729r4.f14559a) && nz1.m7903b(this.f14560b, c2729r4.f14560b);
    }

    public final int hashCode() {
        return this.f14560b.hashCode() + (this.f14559a.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("ImageKey(name=", this.f14559a, ", type=", this.f14560b, ")");
    }

    public C2729r4() {
        this.f14559a = "studio_square_thumbnail";
        this.f14560b = "PLAYLIST_IMAGE_TYPE_CUSTOM_THUMBNAIL";
    }
}
