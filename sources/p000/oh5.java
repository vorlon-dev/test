package p000;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oh5 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f11836a;

    static {
        byte[] bArr = new byte[0];
        f11836a = bArr;
        ByteBuffer.wrap(bArr);
        y85.m11538o(bArr, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public static int m8139a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static int m8140b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* JADX INFO: renamed from: c */
    public static void m8141c() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
