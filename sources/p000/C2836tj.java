package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: tj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2836tj extends zb0 {

    /* JADX INFO: renamed from: a */
    public final String f16136a;

    /* JADX INFO: renamed from: b */
    public final byte[] f16137b;

    public C2836tj(String str, byte[] bArr) {
        this.f16136a = str;
        this.f16137b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zb0)) {
            return false;
        }
        zb0 zb0Var = (zb0) obj;
        C2836tj c2836tj = (C2836tj) zb0Var;
        if (this.f16136a.equals(c2836tj.f16136a)) {
            return Arrays.equals(this.f16137b, zb0Var instanceof C2836tj ? ((C2836tj) zb0Var).f16137b : c2836tj.f16137b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16137b) ^ ((this.f16136a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "File{filename=" + this.f16136a + ", contents=" + Arrays.toString(this.f16137b) + "}";
    }
}
