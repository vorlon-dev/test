package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n76 implements i76 {

    /* JADX INFO: renamed from: d */
    public static final mw0 f11016d = new mw0(8);

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f11017a;

    /* JADX INFO: renamed from: b */
    public final byte[] f11018b;

    /* JADX INFO: renamed from: c */
    public final byte[] f11019c;

    public n76(byte[] bArr) throws GeneralSecurityException {
        i15.m4769C(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f11017a = secretKeySpec;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use AES-CMAC in FIPS-mode.");
            throw null;
        }
        Cipher cipher = (Cipher) f11016d.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM10175M = tx3.m10175M(cipher.doFinal(new byte[16]));
        this.f11018b = bArrM10175M;
        this.f11019c = tx3.m10175M(bArrM10175M);
    }

    @Override // p000.i76
    /* JADX INFO: renamed from: b */
    public final byte[] mo4837b(int i, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrM10753C;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use AES-CMAC in FIPS-mode.");
            return null;
        }
        Cipher cipher = (Cipher) f11016d.get();
        cipher.init(1, this.f11017a);
        int length = bArr.length;
        int i2 = length == 0 ? 1 : ((length - 1) / 16) + 1;
        if ((i2 << 4) == bArr.length) {
            bArrM10753C = vx5.m10752B(bArr, (i2 - 1) << 4, 16, this.f11018b);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (i2 - 1) << 4, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                C0522cg.m1952l("x must be smaller than a block.");
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrM10753C = vx5.m10753C(bArrCopyOf, this.f11019c);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i3 = 0; i3 < i2 - 1; i3++) {
            int i4 = i3 << 4;
            for (int i5 = 0; i5 < 16; i5++) {
                bArr3[i5] = (byte) (bArr2[i5] ^ bArr[i5 + i4]);
            }
            if (cipher.doFinal(bArr3, 0, 16, bArr2) != 16) {
                C0522cg.m1953m("Cipher didn't write full block");
                return null;
            }
        }
        for (int i6 = 0; i6 < 16; i6++) {
            bArr3[i6] = (byte) (bArr2[i6] ^ bArrM10753C[i6]);
        }
        if (cipher.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return 16 == i ? bArr2 : Arrays.copyOf(bArr2, i);
        }
        C0522cg.m1953m("Cipher didn't write full block");
        return null;
    }
}
