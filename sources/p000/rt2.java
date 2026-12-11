package p000;

import com.music.innertube.models.response.C1083x265a3778;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rt2 {
    public static final C1083x265a3778 Companion = new C1083x265a3778();

    /* JADX INFO: renamed from: a */
    public final String f15004a;

    /* JADX INFO: renamed from: b */
    public final qt2 f15005b;

    public /* synthetic */ rt2(int i, String str, qt2 qt2Var) {
        if ((i & 1) == 0) {
            this.f15004a = null;
        } else {
            this.f15004a = str;
        }
        if ((i & 2) == 0) {
            this.f15005b = null;
        } else {
            this.f15005b = qt2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt2)) {
            return false;
        }
        rt2 rt2Var = (rt2) obj;
        return nz1.m7903b(this.f15004a, rt2Var.f15004a) && nz1.m7903b(this.f15005b, rt2Var.f15005b);
    }

    public final int hashCode() {
        String str = this.f15004a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        qt2 qt2Var = this.f15005b;
        return iHashCode + (qt2Var != null ? qt2Var.hashCode() : 0);
    }

    public final String toString() {
        return "EngagementPanelSectionListRenderer(panelIdentifier=" + this.f15004a + ", content=" + this.f15005b + ")";
    }
}
