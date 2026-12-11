package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wt5 extends AbstractC2439kx {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f18549d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wt5(byte[] bArr, int i, int i2) {
        super(bArr, i);
        this.f18549d = i2;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: B */
    public final int mo6942B() {
        switch (this.f18549d) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: E */
    public final int[] mo6945E(int i, int[] iArr) {
        switch (this.f18549d) {
            case 0:
                if (iArr.length != 3) {
                    qg1.m9204l("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(iArr.length << 5)});
                    return null;
                }
                int[] iArr2 = new int[16];
                int[] iArr3 = (int[]) this.f9514c;
                int[] iArr4 = st5.f15698a;
                System.arraycopy(iArr4, 0, iArr2, 0, iArr4.length);
                System.arraycopy(iArr3, 0, iArr2, iArr4.length, 8);
                iArr2[12] = i;
                System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
                return iArr2;
            default:
                if (iArr.length != 6) {
                    qg1.m9204l("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(iArr.length << 5)});
                    return null;
                }
                int[] iArr5 = new int[16];
                int[] iArrM9912e = st5.m9912e((int[]) this.f9514c, iArr);
                int[] iArr6 = st5.f15698a;
                System.arraycopy(iArr6, 0, iArr5, 0, iArr6.length);
                System.arraycopy(iArrM9912e, 0, iArr5, iArr6.length, 8);
                iArr5[12] = i;
                iArr5[13] = 0;
                iArr5[14] = iArr[4];
                iArr5[15] = iArr[5];
                return iArr5;
        }
    }
}
