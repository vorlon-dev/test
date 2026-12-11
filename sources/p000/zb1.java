package p000;

import com.music.innertube.models.body.GetSearchSuggestionsBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class zb1 {
    public static final GetSearchSuggestionsBody$Companion Companion = new GetSearchSuggestionsBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f20413a;

    /* JADX INFO: renamed from: b */
    public final String f20414b;

    public /* synthetic */ zb1(int i, n80 n80Var, String str) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, yb1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f20413a = n80Var;
        this.f20414b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb1)) {
            return false;
        }
        zb1 zb1Var = (zb1) obj;
        return nz1.m7903b(this.f20413a, zb1Var.f20413a) && nz1.m7903b(this.f20414b, zb1Var.f20414b);
    }

    public final int hashCode() {
        return this.f20414b.hashCode() + (this.f20413a.hashCode() * 31);
    }

    public final String toString() {
        return "GetSearchSuggestionsBody(context=" + this.f20413a + ", input=" + this.f20414b + ")";
    }
}
