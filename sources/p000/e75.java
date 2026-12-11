package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e75 {

    /* JADX INFO: renamed from: a */
    public final byte[] f4142a;

    public e75(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        this.f4142a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    /* JADX INFO: renamed from: a */
    public static e75 m3328a(byte[] bArr) {
        if (bArr == null) {
            C0522cg.m1954n("data must be non-null");
            return null;
        }
        int length = bArr.length;
        if (length > bArr.length) {
            length = bArr.length;
        }
        return new e75(bArr, length);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m3329b() {
        byte[] bArr = this.f4142a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e75) {
            return Arrays.equals(((e75) obj).f4142a, this.f4142a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4142a);
    }

    public final String toString() {
        return n32.m7633i("Bytes(", im4.m4972B(this.f4142a), ")");
    }
}
