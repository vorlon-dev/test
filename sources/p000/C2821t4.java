package p000;

import com.music.innertube.models.body.Action$SetCustomThumbnailAction$Companion;

/* JADX INFO: renamed from: t4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2821t4 extends AbstractC2860u4 {
    public static final Action$SetCustomThumbnailAction$Companion Companion = new Action$SetCustomThumbnailAction$Companion();

    /* JADX INFO: renamed from: b */
    public final String f15844b;

    /* JADX INFO: renamed from: c */
    public final C2777s4 f15845c;

    public /* synthetic */ C2821t4(int i, String str, C2777s4 c2777s4) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C2590o4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f15844b = "ACTION_SET_CUSTOM_THUMBNAIL";
        } else {
            this.f15844b = str;
        }
        this.f15845c = c2777s4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2821t4)) {
            return false;
        }
        C2821t4 c2821t4 = (C2821t4) obj;
        return nz1.m7903b(this.f15844b, c2821t4.f15844b) && nz1.m7903b(this.f15845c, c2821t4.f15845c);
    }

    public final int hashCode() {
        return this.f15845c.hashCode() + (this.f15844b.hashCode() * 31);
    }

    public final String toString() {
        return "SetCustomThumbnailAction(action=" + this.f15844b + ", addedCustomThumbnail=" + this.f15845c + ")";
    }
}
