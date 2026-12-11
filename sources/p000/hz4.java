package p000;

import com.music.innertube.models.C1029xb1b26e6a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class hz4 {
    public static final C1029xb1b26e6a Companion = new C1029xb1b26e6a();

    /* JADX INFO: renamed from: a */
    public final String f6876a;

    /* JADX INFO: renamed from: b */
    public final String f6877b;

    public /* synthetic */ hz4(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f6876a = null;
        } else {
            this.f6876a = str;
        }
        if ((i & 2) == 0) {
            this.f6877b = null;
        } else {
            this.f6877b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz4)) {
            return false;
        }
        hz4 hz4Var = (hz4) obj;
        return nz1.m7903b(this.f6876a, hz4Var.f6876a) && nz1.m7903b(this.f6877b, hz4Var.f6877b);
    }

    public final int hashCode() {
        String str = this.f6876a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6877b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("ContinuationCommand(token=", this.f6876a, ", request=", this.f6877b, ")");
    }
}
