package p000;

import com.music.innertube.models.response.C1065x9c9d5cd9;

/* JADX INFO: renamed from: b7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C0461b7 {
    public static final C1065x9c9d5cd9 Companion = new C1065x9c9d5cd9();

    /* JADX INFO: renamed from: a */
    public final String f1359a;

    /* JADX INFO: renamed from: b */
    public final String f1360b;

    public /* synthetic */ C0461b7(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, C0013a7.INSTANCE.getDescriptor());
            throw null;
        }
        this.f1359a = str;
        this.f1360b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0461b7)) {
            return false;
        }
        C0461b7 c0461b7 = (C0461b7) obj;
        return nz1.m7903b(this.f1359a, c0461b7.f1359a) && nz1.m7903b(this.f1360b, c0461b7.f1360b);
    }

    public final int hashCode() {
        return this.f1360b.hashCode() + (this.f1359a.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("PlaylistEditVideoAddedResultData(setVideoId=", this.f1359a, ", videoId=", this.f1360b, ")");
    }
}
