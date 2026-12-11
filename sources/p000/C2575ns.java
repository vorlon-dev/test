package p000;

import com.music.innertube.models.response.BrowseResponse$Companion;
import java.util.List;

/* JADX INFO: renamed from: ns */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2575ns {
    public static final BrowseResponse$Companion Companion = new BrowseResponse$Companion();

    /* JADX INFO: renamed from: h */
    public static final w52[] f11340h = {null, null, tx3.m10190r(i62.f6985a, new C2686q2(7)), null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final C0442ar f11341a;

    /* JADX INFO: renamed from: b */
    public final C2127ir f11342b;

    /* JADX INFO: renamed from: c */
    public final List f11343c;

    /* JADX INFO: renamed from: d */
    public final C0443as f11344d;

    /* JADX INFO: renamed from: e */
    public final C1399es f11345e;

    /* JADX INFO: renamed from: f */
    public final jp3 f11346f;

    /* JADX INFO: renamed from: g */
    public final he4 f11347g;

    public /* synthetic */ C2575ns(int i, C0442ar c0442ar, C2127ir c2127ir, List list, C0443as c0443as, C1399es c1399es, jp3 jp3Var, he4 he4Var) {
        if (127 != (i & 127)) {
            u30.m10260U(i, 127, C3056yq.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11341a = c0442ar;
        this.f11342b = c2127ir;
        this.f11343c = list;
        this.f11344d = c0443as;
        this.f11345e = c1399es;
        this.f11346f = jp3Var;
        this.f11347g = he4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2575ns)) {
            return false;
        }
        C2575ns c2575ns = (C2575ns) obj;
        return nz1.m7903b(this.f11341a, c2575ns.f11341a) && nz1.m7903b(this.f11342b, c2575ns.f11342b) && nz1.m7903b(this.f11343c, c2575ns.f11343c) && nz1.m7903b(this.f11344d, c2575ns.f11344d) && nz1.m7903b(this.f11345e, c2575ns.f11345e) && nz1.m7903b(this.f11346f, c2575ns.f11346f) && nz1.m7903b(this.f11347g, c2575ns.f11347g);
    }

    public final int hashCode() {
        C0442ar c0442ar = this.f11341a;
        int iHashCode = (c0442ar == null ? 0 : c0442ar.hashCode()) * 31;
        C2127ir c2127ir = this.f11342b;
        int iHashCode2 = (iHashCode + (c2127ir == null ? 0 : c2127ir.hashCode())) * 31;
        List list = this.f11343c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C0443as c0443as = this.f11344d;
        int iHashCode4 = (iHashCode3 + (c0443as == null ? 0 : c0443as.hashCode())) * 31;
        C1399es c1399es = this.f11345e;
        int iHashCode5 = (this.f11346f.hashCode() + ((iHashCode4 + (c1399es == null ? 0 : c1399es.hashCode())) * 31)) * 31;
        he4 he4Var = this.f11347g;
        return iHashCode5 + (he4Var != null ? he4Var.hashCode() : 0);
    }

    public final String toString() {
        return "BrowseResponse(contents=" + this.f11341a + ", continuationContents=" + this.f11342b + ", onResponseReceivedActions=" + this.f11343c + ", header=" + this.f11344d + ", microformat=" + this.f11345e + ", responseContext=" + this.f11346f + ", background=" + this.f11347g + ")";
    }
}
