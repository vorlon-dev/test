package p000;

import com.music.innertube.models.body.Action$RemoveCustomThumbnailAction$Companion;

/* JADX INFO: renamed from: j4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2352j4 extends AbstractC2860u4 {
    public static final Action$RemoveCustomThumbnailAction$Companion Companion = new Action$RemoveCustomThumbnailAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f8147b;

    /* JADX INFO: renamed from: c */
    public final C1556i4 f8148c;

    public /* synthetic */ C2352j4(int i, String str, C1556i4 c1556i4) {
        this.f8147b = (i & 1) == 0 ? "ACTION_REMOVE_CUSTOM_THUMBNAIL" : str;
        if ((i & 2) == 0) {
            this.f8148c = new C1556i4();
        } else {
            this.f8148c = c1556i4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2352j4)) {
            return false;
        }
        C2352j4 c2352j4 = (C2352j4) obj;
        return nz1.m7903b(this.f8147b, c2352j4.f8147b) && nz1.m7903b(this.f8148c, c2352j4.f8148c);
    }

    public final int hashCode() {
        return this.f8148c.hashCode() + (this.f8147b.hashCode() * 31);
    }

    public final String toString() {
        return "RemoveCustomThumbnailAction(action=" + this.f8147b + ", deletedCustomThumbnail=" + this.f8148c + ")";
    }
}
