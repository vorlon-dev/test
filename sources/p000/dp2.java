package p000;

import com.music.innertube.models.MusicNavigationButtonRenderer$IconStyle$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class dp2 {
    public static final MusicNavigationButtonRenderer$IconStyle$Companion Companion = new MusicNavigationButtonRenderer$IconStyle$Companion();

    /* JADX INFO: renamed from: a */
    public final dq1 f3837a;

    public /* synthetic */ dp2(int i, dq1 dq1Var) {
        if (1 == (i & 1)) {
            this.f3837a = dq1Var;
        } else {
            u30.m10260U(i, 1, cp2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dp2) && nz1.m7903b(this.f3837a, ((dp2) obj).f3837a);
    }

    public final int hashCode() {
        return this.f3837a.f3861a.hashCode();
    }

    public final String toString() {
        return "IconStyle(icon=" + this.f3837a + ")";
    }
}
