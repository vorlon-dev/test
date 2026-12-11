package p000;

import com.music.innertube.models.response.NextResponse$EngagementPanel$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class st2 {
    public static final NextResponse$EngagementPanel$Companion Companion = new NextResponse$EngagementPanel$Companion();

    /* JADX INFO: renamed from: a */
    public final rt2 f15688a;

    public /* synthetic */ st2(int i, rt2 rt2Var) {
        if ((i & 1) == 0) {
            this.f15688a = null;
        } else {
            this.f15688a = rt2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof st2) && nz1.m7903b(this.f15688a, ((st2) obj).f15688a);
    }

    public final int hashCode() {
        rt2 rt2Var = this.f15688a;
        if (rt2Var == null) {
            return 0;
        }
        return rt2Var.hashCode();
    }

    public final String toString() {
        return "EngagementPanel(engagementPanelSectionListRenderer=" + this.f15688a + ")";
    }
}
