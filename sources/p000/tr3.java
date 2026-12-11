package p000;

import com.music.innertube.models.Run$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class tr3 {
    public static final Run$Companion Companion = new Run$Companion();

    /* JADX INFO: renamed from: a */
    public final String f16463a;

    /* JADX INFO: renamed from: b */
    public final xr2 f16464b;

    public /* synthetic */ tr3(int i, String str, xr2 xr2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, sr3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16463a = str;
        this.f16464b = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr3)) {
            return false;
        }
        tr3 tr3Var = (tr3) obj;
        return nz1.m7903b(this.f16463a, tr3Var.f16463a) && nz1.m7903b(this.f16464b, tr3Var.f16464b);
    }

    public final int hashCode() {
        int iHashCode = this.f16463a.hashCode() * 31;
        xr2 xr2Var = this.f16464b;
        return iHashCode + (xr2Var == null ? 0 : xr2Var.hashCode());
    }

    public final String toString() {
        return "Run(text=" + this.f16463a + ", navigationEndpoint=" + this.f16464b + ")";
    }

    public tr3(String str, xr2 xr2Var) {
        str.getClass();
        this.f16463a = str;
        this.f16464b = xr2Var;
    }
}
