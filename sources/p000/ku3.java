package p000;

import com.music.innertube.models.body.SearchBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ku3 {
    public static final SearchBody$Companion Companion = new SearchBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f9468a;

    /* JADX INFO: renamed from: b */
    public final String f9469b;

    /* JADX INFO: renamed from: c */
    public final String f9470c;

    public /* synthetic */ ku3(int i, n80 n80Var, String str, String str2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, ju3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9468a = n80Var;
        this.f9469b = str;
        this.f9470c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku3)) {
            return false;
        }
        ku3 ku3Var = (ku3) obj;
        return nz1.m7903b(this.f9468a, ku3Var.f9468a) && nz1.m7903b(this.f9469b, ku3Var.f9469b) && nz1.m7903b(this.f9470c, ku3Var.f9470c);
    }

    public final int hashCode() {
        int iHashCode = this.f9468a.hashCode() * 31;
        String str = this.f9469b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9470c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchBody(context=");
        sb.append(this.f9468a);
        sb.append(", query=");
        sb.append(this.f9469b);
        sb.append(", params=");
        return vc4.m10665r(sb, this.f9470c, ")");
    }

    public ku3(n80 n80Var, String str, String str2) {
        this.f9468a = n80Var;
        this.f9469b = str;
        this.f9470c = str2;
    }
}
