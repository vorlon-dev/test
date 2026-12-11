package p000;

import com.music.innertube.models.comment.C1054xdc195689;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class q20 {
    public static final C1054xdc195689 Companion = new C1054xdc195689();

    /* JADX INFO: renamed from: a */
    public final String f13816a;

    /* JADX INFO: renamed from: b */
    public final p20 f13817b;

    public /* synthetic */ q20(int i, String str, p20 p20Var) {
        if ((i & 1) == 0) {
            this.f13816a = null;
        } else {
            this.f13816a = str;
        }
        if ((i & 2) == 0) {
            this.f13817b = null;
        } else {
            this.f13817b = p20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q20)) {
            return false;
        }
        q20 q20Var = (q20) obj;
        return nz1.m7903b(this.f13816a, q20Var.f13816a) && nz1.m7903b(this.f13817b, q20Var.f13817b);
    }

    public final int hashCode() {
        String str = this.f13816a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        p20 p20Var = this.f13817b;
        return iHashCode + (p20Var != null ? p20Var.hashCode() : 0);
    }

    public final String toString() {
        return "EngagementToolbarSurfaceEntityPayload(key=" + this.f13816a + ", toolbar=" + this.f13817b + ")";
    }
}
