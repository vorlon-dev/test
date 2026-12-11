package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ld3 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f9837a;

    /* JADX INFO: renamed from: b */
    public final String f9838b;

    public ld3(String str, ArrayList arrayList) {
        this.f9837a = arrayList;
        this.f9838b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld3)) {
            return false;
        }
        ld3 ld3Var = (ld3) obj;
        return this.f9837a.equals(ld3Var.f9837a) && nz1.m7903b(this.f9838b, ld3Var.f9838b);
    }

    public final int hashCode() {
        int iHashCode = this.f9837a.hashCode() * 31;
        String str = this.f9838b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PlaylistContinuationPage(songs=" + this.f9837a + ", continuation=" + this.f9838b + ")";
    }
}
