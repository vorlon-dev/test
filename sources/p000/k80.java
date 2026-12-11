package p000;

import com.music.innertube.models.Context$User$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class k80 {
    public static final Context$User$Companion Companion = new Context$User$Companion();

    /* JADX INFO: renamed from: a */
    public final boolean f9003a;

    /* JADX INFO: renamed from: b */
    public final String f9004b;

    public /* synthetic */ k80(int i, String str, boolean z) {
        this.f9003a = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.f9004b = null;
        } else {
            this.f9004b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k80)) {
            return false;
        }
        k80 k80Var = (k80) obj;
        return this.f9003a == k80Var.f9003a && nz1.m7903b(this.f9004b, k80Var.f9004b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f9003a) * 31;
        String str = this.f9004b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "User(lockedSafetyMode=" + this.f9003a + ", onBehalfOfUser=" + this.f9004b + ")";
    }

    public k80(int i) {
        this.f9003a = false;
        this.f9004b = null;
    }
}
