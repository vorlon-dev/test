package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u64 {

    /* JADX INFO: renamed from: a */
    public final String f16795a;

    /* JADX INFO: renamed from: b */
    public final byte[] f16796b;

    public u64(String str, byte[] bArr) {
        str.getClass();
        bArr.getClass();
        this.f16795a = str;
        this.f16796b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u64)) {
            return false;
        }
        u64 u64Var = (u64) obj;
        return this.f16795a.equals(u64Var.f16795a) && Arrays.equals(this.f16796b, u64Var.f16796b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16796b) + (this.f16795a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredLogFile(id=" + this.f16795a + ", bytes=" + Arrays.toString(this.f16796b) + ')';
    }
}
