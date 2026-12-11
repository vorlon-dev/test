package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: te */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2831te {

    /* JADX INFO: renamed from: a */
    public final String f16050a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f16051b;

    /* JADX INFO: renamed from: c */
    public final C3012xq f16052c;

    public C2831te(String str, ArrayList arrayList, C3012xq c3012xq) {
        str.getClass();
        this.f16050a = str;
        this.f16051b = arrayList;
        this.f16052c = c3012xq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2831te)) {
            return false;
        }
        C2831te c2831te = (C2831te) obj;
        return nz1.m7903b(this.f16050a, c2831te.f16050a) && this.f16051b.equals(c2831te.f16051b) && nz1.m7903b(this.f16052c, c2831te.f16052c);
    }

    public final int hashCode() {
        int iHashCode = (this.f16051b.hashCode() + (this.f16050a.hashCode() * 31)) * 31;
        C3012xq c3012xq = this.f16052c;
        return iHashCode + (c3012xq == null ? 0 : c3012xq.hashCode());
    }

    public final String toString() {
        return "ArtistSection(title=" + this.f16050a + ", items=" + this.f16051b + ", moreEndpoint=" + this.f16052c + ")";
    }
}
