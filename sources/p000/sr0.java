package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sr0 {

    /* JADX INFO: renamed from: a */
    public final wr0 f15654a;

    /* JADX INFO: renamed from: b */
    public final byte[] f15655b;

    public sr0(wr0 wr0Var, byte[] bArr) {
        if (wr0Var == null) {
            C0522cg.m1954n("encoding is null");
            throw null;
        }
        if (bArr == null) {
            C0522cg.m1954n("bytes is null");
            throw null;
        }
        this.f15654a = wr0Var;
        this.f15655b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr0)) {
            return false;
        }
        sr0 sr0Var = (sr0) obj;
        if (this.f15654a.equals(sr0Var.f15654a)) {
            return Arrays.equals(this.f15655b, sr0Var.f15655b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15655b) ^ ((this.f15654a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f15654a + ", bytes=[...]}";
    }
}
