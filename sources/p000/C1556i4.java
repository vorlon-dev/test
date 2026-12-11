package p000;

import com.music.innertube.models.body.C1045xe703190f;

/* JADX INFO: renamed from: i4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1556i4 {
    public static final C1045xe703190f Companion = new C1045xe703190f();

    /* JADX INFO: renamed from: a */
    public final String f6949a;

    /* JADX INFO: renamed from: b */
    public final String f6950b;

    public /* synthetic */ C1556i4(int i, String str, String str2) {
        this.f6949a = (i & 1) == 0 ? "studio_square_thumbnail" : str;
        if ((i & 2) == 0) {
            this.f6950b = "PLAYLIST_IMAGE_TYPE_CUSTOM_THUMBNAIL";
        } else {
            this.f6950b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1556i4)) {
            return false;
        }
        C1556i4 c1556i4 = (C1556i4) obj;
        return nz1.m7903b(this.f6949a, c1556i4.f6949a) && nz1.m7903b(this.f6950b, c1556i4.f6950b);
    }

    public final int hashCode() {
        return this.f6950b.hashCode() + (this.f6949a.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("DeletedCustomThumbnail(name=", this.f6949a, ", type=", this.f6950b, ")");
    }

    public C1556i4() {
        this.f6949a = "studio_square_thumbnail";
        this.f6950b = "PLAYLIST_IMAGE_TYPE_CUSTOM_THUMBNAIL";
    }
}
