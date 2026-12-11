package p000;

import com.music.innertube.models.SearchEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class mu3 extends yr0 {
    public static final SearchEndpoint$Companion Companion = new SearchEndpoint$Companion();

    /* JADX INFO: renamed from: b */
    public final String f10808b;

    /* JADX INFO: renamed from: c */
    public final String f10809c;

    public /* synthetic */ mu3(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, lu3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f10808b = str;
        this.f10809c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu3)) {
            return false;
        }
        mu3 mu3Var = (mu3) obj;
        return nz1.m7903b(this.f10808b, mu3Var.f10808b) && nz1.m7903b(this.f10809c, mu3Var.f10809c);
    }

    public final int hashCode() {
        String str = this.f10808b;
        return this.f10809c.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return vc4.m10664q("SearchEndpoint(params=", this.f10808b, ", query=", this.f10809c, ")");
    }
}
