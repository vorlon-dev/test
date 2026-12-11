package p000;

import com.music.innertube.models.response.ImageUploadResponse$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class vq1 {
    public static final ImageUploadResponse$Companion Companion = new ImageUploadResponse$Companion();

    /* JADX INFO: renamed from: a */
    public final String f17818a;

    public /* synthetic */ vq1(int i, String str) {
        if (1 == (i & 1)) {
            this.f17818a = str;
        } else {
            u30.m10260U(i, 1, uq1.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vq1) && nz1.m7903b(this.f17818a, ((vq1) obj).f17818a);
    }

    public final int hashCode() {
        return this.f17818a.hashCode();
    }

    public final String toString() {
        return n32.m7633i("ImageUploadResponse(encryptedBlobId=", this.f17818a, ")");
    }
}
