package p000;

import com.music.innertube.models.response.NextResponse$ContinuationContents$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class kt2 {
    public static final NextResponse$ContinuationContents$Companion Companion = new NextResponse$ContinuationContents$Companion();

    /* JADX INFO: renamed from: a */
    public final ud3 f9447a;

    public /* synthetic */ kt2(int i, ud3 ud3Var) {
        if (1 == (i & 1)) {
            this.f9447a = ud3Var;
        } else {
            u30.m10260U(i, 1, jt2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kt2) && nz1.m7903b(this.f9447a, ((kt2) obj).f9447a);
    }

    public final int hashCode() {
        return this.f9447a.hashCode();
    }

    public final String toString() {
        return "ContinuationContents(playlistPanelContinuation=" + this.f9447a + ")";
    }
}
