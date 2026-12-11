package p000;

import com.music.innertube.models.BrowseEndpoint$Companion;

/* JADX INFO: renamed from: xq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C3012xq extends yr0 {
    public static final BrowseEndpoint$Companion Companion = new BrowseEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public final String f19115b;

    /* JADX INFO: renamed from: c */
    public final String f19116c;

    /* JADX INFO: renamed from: d */
    public final C2970wq f19117d;

    public /* synthetic */ C3012xq(int i, String str, String str2, C2970wq c2970wq) {
        if (1 != (i & 1)) {
            u30.m10260U(i, 1, C2803sq.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19115b = str;
        if ((i & 2) == 0) {
            this.f19116c = null;
        } else {
            this.f19116c = str2;
        }
        if ((i & 4) == 0) {
            this.f19117d = null;
        } else {
            this.f19117d = c2970wq;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3012xq)) {
            return false;
        }
        C3012xq c3012xq = (C3012xq) obj;
        return nz1.m7903b(this.f19115b, c3012xq.f19115b) && nz1.m7903b(this.f19116c, c3012xq.f19116c) && nz1.m7903b(this.f19117d, c3012xq.f19117d);
    }

    public final int hashCode() {
        int iHashCode = this.f19115b.hashCode() * 31;
        String str = this.f19116c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C2970wq c2970wq = this.f19117d;
        return iHashCode2 + (c2970wq != null ? c2970wq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("BrowseEndpoint(browseId=", this.f19115b, ", params=", this.f19116c, ", browseEndpointContextSupportedConfigs=");
        sbM10666s.append(this.f19117d);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }
}
