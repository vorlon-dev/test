package p000;

import com.music.innertube.models.body.BrowseBody$Companion;

/* JADX INFO: renamed from: rq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2755rq {
    public static final BrowseBody$Companion Companion = new BrowseBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f14936a;

    /* JADX INFO: renamed from: b */
    public final String f14937b;

    /* JADX INFO: renamed from: c */
    public final String f14938c;

    /* JADX INFO: renamed from: d */
    public final String f14939d;

    public /* synthetic */ C2755rq(int i, n80 n80Var, String str, String str2, String str3) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, C2712qq.INSTANCE.getDescriptor());
            throw null;
        }
        this.f14936a = n80Var;
        this.f14937b = str;
        this.f14938c = str2;
        this.f14939d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2755rq)) {
            return false;
        }
        C2755rq c2755rq = (C2755rq) obj;
        return nz1.m7903b(this.f14936a, c2755rq.f14936a) && nz1.m7903b(this.f14937b, c2755rq.f14937b) && nz1.m7903b(this.f14938c, c2755rq.f14938c) && nz1.m7903b(this.f14939d, c2755rq.f14939d);
    }

    public final int hashCode() {
        int iHashCode = this.f14936a.hashCode() * 31;
        String str = this.f14937b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f14938c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f14939d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrowseBody(context=");
        sb.append(this.f14936a);
        sb.append(", browseId=");
        sb.append(this.f14937b);
        sb.append(", params=");
        return ba0.m1380s(sb, this.f14938c, ", continuation=", this.f14939d, ")");
    }

    public C2755rq(n80 n80Var, String str, String str2) {
        this.f14936a = n80Var;
        this.f14937b = str;
        this.f14938c = null;
        this.f14939d = str2;
    }
}
