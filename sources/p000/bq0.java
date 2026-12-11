package p000;

import com.music.innertube.models.response.EditPlaylistResponse$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class bq0 {
    public static final EditPlaylistResponse$Companion Companion = new EditPlaylistResponse$Companion();

    /* JADX INFO: renamed from: a */
    public final C0443as f1677a;

    public /* synthetic */ bq0(int i, C0443as c0443as) {
        if (1 == (i & 1)) {
            this.f1677a = c0443as;
        } else {
            u30.m10260U(i, 1, aq0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bq0) && nz1.m7903b(this.f1677a, ((bq0) obj).f1677a);
    }

    public final int hashCode() {
        C0443as c0443as = this.f1677a;
        if (c0443as == null) {
            return 0;
        }
        return c0443as.hashCode();
    }

    public final String toString() {
        return "EditPlaylistResponse(newHeader=" + this.f1677a + ")";
    }
}
