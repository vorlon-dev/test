package p000;

import com.music.innertube.models.MusicResponsiveListItemRenderer$FlexColumn$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class dq2 {
    public static final MusicResponsiveListItemRenderer$FlexColumn$Companion Companion = new MusicResponsiveListItemRenderer$FlexColumn$Companion();

    /* JADX INFO: renamed from: a */
    public final cq2 f3862a;

    public /* synthetic */ dq2(int i, cq2 cq2Var) {
        if (1 == (i & 1)) {
            this.f3862a = cq2Var;
        } else {
            u30.m10260U(i, 1, aq2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dq2) && nz1.m7903b(this.f3862a, ((dq2) obj).f3862a);
    }

    public final int hashCode() {
        return this.f3862a.hashCode();
    }

    public final String toString() {
        return "FlexColumn(musicResponsiveListItemFlexColumnRenderer=" + this.f3862a + ")";
    }
}
