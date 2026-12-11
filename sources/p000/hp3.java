package p000;

import com.music.innertube.models.ResponseContext$ServiceTrackingParam$Param$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class hp3 {
    public static final ResponseContext$ServiceTrackingParam$Param$Companion Companion = new ResponseContext$ServiceTrackingParam$Param$Companion();

    /* JADX INFO: renamed from: a */
    public final String f6740a;

    /* JADX INFO: renamed from: b */
    public final String f6741b;

    public /* synthetic */ hp3(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, gp3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6740a = str;
        this.f6741b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp3)) {
            return false;
        }
        hp3 hp3Var = (hp3) obj;
        return nz1.m7903b(this.f6740a, hp3Var.f6740a) && nz1.m7903b(this.f6741b, hp3Var.f6741b);
    }

    public final int hashCode() {
        return this.f6741b.hashCode() + (this.f6740a.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("Param(key=", this.f6740a, ", value=", this.f6741b, ")");
    }
}
