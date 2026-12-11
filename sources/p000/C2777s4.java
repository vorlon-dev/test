package p000;

import com.music.innertube.models.body.Action$SetCustomThumbnailAction$AddedCustomThumbnail$Companion;

/* JADX INFO: renamed from: s4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2777s4 {
    public static final Action$SetCustomThumbnailAction$AddedCustomThumbnail$Companion Companion = new Action$SetCustomThumbnailAction$AddedCustomThumbnail$Companion();

    /* JADX INFO: renamed from: a */
    public final C2729r4 f15178a;

    /* JADX INFO: renamed from: b */
    public final String f15179b;

    public /* synthetic */ C2777s4(int i, C2729r4 c2729r4, String str) {
        if (2 != (i & 2)) {
            u30.m10260U(i, 2, C2642p4.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f15178a = new C2729r4();
        } else {
            this.f15178a = c2729r4;
        }
        this.f15179b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2777s4)) {
            return false;
        }
        C2777s4 c2777s4 = (C2777s4) obj;
        return nz1.m7903b(this.f15178a, c2777s4.f15178a) && nz1.m7903b(this.f15179b, c2777s4.f15179b);
    }

    public final int hashCode() {
        return this.f15179b.hashCode() + (this.f15178a.hashCode() * 31);
    }

    public final String toString() {
        return "AddedCustomThumbnail(imageKey=" + this.f15178a + ", playlistScottyEncryptedBlobId=" + this.f15179b + ")";
    }
}
