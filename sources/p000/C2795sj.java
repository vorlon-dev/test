package p000;

import java.util.List;

/* JADX INFO: renamed from: sj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2795sj extends ac0 {

    /* JADX INFO: renamed from: a */
    public final List f15476a;

    /* JADX INFO: renamed from: b */
    public final String f15477b;

    public C2795sj(List list, String str) {
        this.f15476a = list;
        this.f15477b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ac0)) {
            return false;
        }
        C2795sj c2795sj = (C2795sj) ((ac0) obj);
        if (!this.f15476a.equals(c2795sj.f15476a)) {
            return false;
        }
        String str = c2795sj.f15477b;
        String str2 = this.f15477b;
        if (str2 == null) {
            return str == null;
        }
        return str2.equals(str);
    }

    public final int hashCode() {
        int iHashCode = (this.f15476a.hashCode() ^ 1000003) * 1000003;
        String str = this.f15477b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilesPayload{files=");
        sb.append(this.f15476a);
        sb.append(", orgId=");
        return vc4.m10665r(sb, this.f15477b, "}");
    }
}
