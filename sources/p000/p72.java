package p000;

import com.music.innertube.models.body.LikeBody$Target$VideoTarget$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class p72 extends q72 {
    public static final LikeBody$Target$VideoTarget$Companion Companion = new LikeBody$Target$VideoTarget$Companion();

    /* JADX INFO: renamed from: b */
    public final String f13199b;

    public /* synthetic */ p72(int i, String str) {
        if (1 == (i & 1)) {
            this.f13199b = str;
        } else {
            u30.m10260U(i, 1, o72.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p72) && nz1.m7903b(this.f13199b, ((p72) obj).f13199b);
    }

    public final int hashCode() {
        return this.f13199b.hashCode();
    }

    public final String toString() {
        return n32.m7633i("VideoTarget(videoId=", this.f13199b, ")");
    }
}
