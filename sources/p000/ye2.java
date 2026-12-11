package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ye2 {

    /* JADX INFO: renamed from: a */
    public final String f19631a;

    /* JADX INFO: renamed from: b */
    public final int f19632b;

    /* JADX INFO: renamed from: c */
    public final HashMap f19633c;

    public ye2(String str, int i, HashMap map) {
        this.f19631a = str;
        this.f19632b = i;
        this.f19633c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye2)) {
            return false;
        }
        ye2 ye2Var = (ye2) obj;
        return this.f19631a.equals(ye2Var.f19631a) && this.f19632b == ye2Var.f19632b && nz1.m7903b(this.f19633c, ye2Var.f19633c);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f19632b) + (this.f19631a.hashCode() * 31)) * 31;
        HashMap map = this.f19633c;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "PendingRequest(type=" + this.f19631a + ", compressionQuality=" + this.f19632b + ", androidSafOptions=" + this.f19633c + ")";
    }
}
