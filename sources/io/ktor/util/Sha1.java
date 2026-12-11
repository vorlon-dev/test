package io.ktor.util;

import java.util.Arrays;
import p000.AbstractC2606oe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Sha1 implements HashFunction {
    private long messageLength;
    private int unprocessedLimit;
    private final byte[] unprocessed = new byte[64];
    private final int[] words = new int[80];

    /* JADX INFO: renamed from: h0 */
    private int f7431h0 = 1732584193;

    /* JADX INFO: renamed from: h1 */
    private int f7432h1 = -271733879;

    /* JADX INFO: renamed from: h2 */
    private int f7433h2 = -1732584194;

    /* JADX INFO: renamed from: h3 */
    private int f7434h3 = 271733878;

    /* JADX INFO: renamed from: h4 */
    private int f7435h4 = -1009589776;

    private final void processChunk(byte[] bArr, int i) {
        int i2;
        int iLeftRotate;
        int i3;
        int[] iArr = this.words;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= 16) {
                break;
            }
            int i6 = i + 3;
            int i7 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
            i += 4;
            iArr[i5] = i7 | (bArr[i6] & 255);
            i5++;
        }
        for (i2 = 16; i2 < 80; i2++) {
            iArr[i2] = HashFunctionKt.leftRotate(((iArr[i2 - 3] ^ iArr[i2 - 8]) ^ iArr[i2 - 14]) ^ iArr[i2 - 16], 1);
        }
        int i8 = this.f7431h0;
        int i9 = this.f7432h1;
        int iLeftRotate2 = this.f7433h2;
        int i10 = this.f7434h3;
        int i11 = this.f7435h4;
        while (i4 < 80) {
            if (i4 < 20) {
                iLeftRotate = HashFunctionKt.leftRotate(i8, 5) + (((iLeftRotate2 ^ i10) & i9) ^ i10) + i11 + 1518500249;
                i3 = iArr[i4];
            } else if (i4 < 40) {
                iLeftRotate = HashFunctionKt.leftRotate(i8, 5) + ((i9 ^ iLeftRotate2) ^ i10) + i11 + 1859775393;
                i3 = iArr[i4];
            } else if (i4 < 60) {
                iLeftRotate = ((HashFunctionKt.leftRotate(i8, 5) + (((iLeftRotate2 | i10) & i9) | (iLeftRotate2 & i10))) + i11) - 1894007588;
                i3 = iArr[i4];
            } else {
                iLeftRotate = ((HashFunctionKt.leftRotate(i8, 5) + ((i9 ^ iLeftRotate2) ^ i10)) + i11) - 899497514;
                i3 = iArr[i4];
            }
            int i12 = iLeftRotate + i3;
            i4++;
            i11 = i10;
            i10 = iLeftRotate2;
            iLeftRotate2 = HashFunctionKt.leftRotate(i9, 30);
            i9 = i8;
            i8 = i12;
        }
        this.f7431h0 += i8;
        this.f7432h1 += i9;
        this.f7433h2 += iLeftRotate2;
        this.f7434h3 += i10;
        this.f7435h4 += i11;
    }

    private final void reset() {
        this.messageLength = 0L;
        byte[] bArr = this.unprocessed;
        Arrays.fill(bArr, 0, bArr.length, (byte) 0);
        this.unprocessedLimit = 0;
        int[] iArr = this.words;
        Arrays.fill(iArr, 0, iArr.length, 0);
        this.f7431h0 = 1732584193;
        this.f7432h1 = -271733879;
        this.f7433h2 = -1732584194;
        this.f7434h3 = 271733878;
        this.f7435h4 = -1009589776;
    }

    @Override // io.ktor.util.HashFunction
    public byte[] digest() {
        byte[] bArr = this.unprocessed;
        int i = this.unprocessedLimit;
        long j = this.messageLength * 8;
        int i2 = i + 1;
        bArr[i] = -128;
        if (i2 > 56) {
            Arrays.fill(bArr, i2, 64, (byte) 0);
            processChunk(bArr, 0);
            Arrays.fill(bArr, 0, i2, (byte) 0);
        } else {
            Arrays.fill(bArr, i2, 56, (byte) 0);
        }
        bArr[56] = (byte) (j >>> 56);
        bArr[57] = (byte) (j >>> 48);
        bArr[58] = (byte) (j >>> 40);
        bArr[59] = (byte) (j >>> 32);
        bArr[60] = (byte) (j >>> 24);
        bArr[61] = (byte) (j >>> 16);
        bArr[62] = (byte) (j >>> 8);
        bArr[63] = (byte) j;
        processChunk(bArr, 0);
        int i3 = this.f7431h0;
        int i4 = this.f7432h1;
        int i5 = this.f7433h2;
        int i6 = this.f7434h3;
        int i7 = this.f7435h4;
        reset();
        return new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3, (byte) (i4 >> 24), (byte) (i4 >> 16), (byte) (i4 >> 8), (byte) i4, (byte) (i5 >> 24), (byte) (i5 >> 16), (byte) (i5 >> 8), (byte) i5, (byte) (i6 >> 24), (byte) (i6 >> 16), (byte) (i6 >> 8), (byte) i6, (byte) (i7 >> 24), (byte) (i7 >> 16), (byte) (i7 >> 8), (byte) i7};
    }

    @Override // io.ktor.util.HashFunction
    public void update(byte[] bArr, int i, int i2) {
        bArr.getClass();
        this.messageLength += (long) i2;
        int i3 = i + i2;
        byte[] bArr2 = this.unprocessed;
        int i4 = this.unprocessedLimit;
        if (i4 > 0) {
            int i5 = i2 + i4;
            if (i5 < 64) {
                AbstractC2606oe.m8090j(bArr, i4, i, bArr2, i3);
                this.unprocessedLimit = i5;
                return;
            } else {
                int i6 = (64 - i4) + i;
                AbstractC2606oe.m8090j(bArr, i4, i, bArr2, i6);
                processChunk(bArr2, 0);
                this.unprocessedLimit = 0;
                i = i6;
            }
        }
        while (i < i3) {
            int i7 = i + 64;
            if (i7 > i3) {
                AbstractC2606oe.m8090j(bArr, 0, i, bArr2, i3);
                this.unprocessedLimit = i3 - i;
                return;
            } else {
                processChunk(bArr, i);
                i = i7;
            }
        }
    }
}
