package p000;

import com.music.innertube.models.response.BrowseResponse$ContinuationContents$Companion;

/* JADX INFO: renamed from: ir */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2127ir {
    public static final BrowseResponse$ContinuationContents$Companion Companion = new BrowseResponse$ContinuationContents$Companion();

    /* JADX INFO: renamed from: a */
    public final C1542hr f7480a;

    /* JADX INFO: renamed from: b */
    public final C1451fr f7481b;

    /* JADX INFO: renamed from: c */
    public final C1327dr f7482c;

    /* JADX INFO: renamed from: d */
    public final sq2 f7483d;

    public /* synthetic */ C2127ir(int i, C1542hr c1542hr, C1451fr c1451fr, C1327dr c1327dr, sq2 sq2Var) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, C0490br.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7480a = c1542hr;
        this.f7481b = c1451fr;
        this.f7482c = c1327dr;
        this.f7483d = sq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2127ir)) {
            return false;
        }
        C2127ir c2127ir = (C2127ir) obj;
        return nz1.m7903b(this.f7480a, c2127ir.f7480a) && nz1.m7903b(this.f7481b, c2127ir.f7481b) && nz1.m7903b(this.f7482c, c2127ir.f7482c) && nz1.m7903b(this.f7483d, c2127ir.f7483d);
    }

    public final int hashCode() {
        C1542hr c1542hr = this.f7480a;
        int iHashCode = (c1542hr == null ? 0 : c1542hr.hashCode()) * 31;
        C1451fr c1451fr = this.f7481b;
        int iHashCode2 = (iHashCode + (c1451fr == null ? 0 : c1451fr.hashCode())) * 31;
        C1327dr c1327dr = this.f7482c;
        int iHashCode3 = (iHashCode2 + (c1327dr == null ? 0 : c1327dr.hashCode())) * 31;
        sq2 sq2Var = this.f7483d;
        return iHashCode3 + (sq2Var != null ? sq2Var.hashCode() : 0);
    }

    public final String toString() {
        return "ContinuationContents(sectionListContinuation=" + this.f7480a + ", musicPlaylistShelfContinuation=" + this.f7481b + ", gridContinuation=" + this.f7482c + ", musicShelfContinuation=" + this.f7483d + ")";
    }
}
