package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class st5 {

    /* JADX INFO: renamed from: a */
    public static final int[] f15698a = m9911d(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a */
    public static void m9908a(int i, int i2, int i3, int i4, int[] iArr) {
        int i5 = iArr[i] + iArr[i2];
        iArr[i] = i5;
        int i6 = i5 ^ iArr[i4];
        int i7 = (i6 >>> (-16)) | (i6 << 16);
        iArr[i4] = i7;
        int i8 = iArr[i3] + i7;
        iArr[i3] = i8;
        int i9 = iArr[i2] ^ i8;
        int i10 = (i9 >>> (-12)) | (i9 << 12);
        iArr[i2] = i10;
        int i11 = iArr[i] + i10;
        iArr[i] = i11;
        int i12 = iArr[i4] ^ i11;
        int i13 = (i12 >>> (-8)) | (i12 << 8);
        iArr[i4] = i13;
        int i14 = iArr[i3] + i13;
        iArr[i3] = i14;
        int i15 = iArr[i2] ^ i14;
        iArr[i2] = (i15 >>> (-7)) | (i15 << 7);
    }

    /* JADX INFO: renamed from: b */
    public static void m9909b(int[] iArr) {
        for (int i = 0; i < 10; i++) {
            m9908a(0, 4, 8, 12, iArr);
            m9908a(1, 5, 9, 13, iArr);
            m9908a(2, 6, 10, 14, iArr);
            m9908a(3, 7, 11, 15, iArr);
            m9908a(0, 5, 10, 15, iArr);
            m9908a(1, 6, 11, 12, iArr);
            m9908a(2, 7, 8, 13, iArr);
            m9908a(3, 4, 9, 14, iArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m9910c(byte[] bArr, byte[] bArr2) {
        int[] iArrM9912e = m9912e(m9911d(bArr), m9911d(bArr2));
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArrM9912e.length << 2).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM9912e);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: d */
    public static int[] m9911d(byte[] bArr) {
        if (bArr.length % 4 != 0) {
            C0522cg.m1952l("invalid input length");
            return null;
        }
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m9912e(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        int[] iArr4 = f15698a;
        System.arraycopy(iArr4, 0, iArr3, 0, iArr4.length);
        System.arraycopy(iArr, 0, iArr3, iArr4.length, 8);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        m9909b(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }
}
