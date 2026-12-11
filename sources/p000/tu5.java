package p000;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tu5 implements yk5 {

    /* JADX INFO: renamed from: a */
    public final byte[] f16511a;

    /* JADX INFO: renamed from: b */
    public final int f16512b;

    /* JADX INFO: renamed from: c */
    public final i76 f16513c;

    public tu5(byte[] bArr, e75 e75Var, int i) {
        this.f16513c = ym4.m11684Q(h76.m4442D0(f76.m3568b(bArr.length), new v45(e75.m3328a(bArr), 2)));
        this.f16511a = e75Var.m3329b();
        this.f16512b = i;
    }

    /* JADX INFO: renamed from: c */
    public static tu5 m10155c(fr5 fr5Var) throws GeneralSecurityException {
        lr5 lr5Var = fr5Var.f5352j;
        int i = lr5Var.f10152b;
        if (i >= 8 && i <= 12) {
            return new tu5(((e75) fr5Var.f5353k.f17465b).m3329b(), fr5Var.f5354l, lr5Var.f10152b);
        }
        nl5.m7797e("invalid salt size");
        return null;
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0522cg.m1954n("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f16511a;
        int length2 = bArr3.length;
        int i = this.f16512b;
        if (length < length2 + i + 28) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        int length3 = bArr3.length + i;
        byte[] bArrM10156d = m10156d(Arrays.copyOfRange(bArr, bArr3.length, length3));
        if (!vc4.m10650c(2)) {
            nl5.m7797e("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        SecretKeySpec secretKeySpecM9651c = rs5.m9651c(bArrM10156d);
        int i2 = length3 + 12;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length3, i2);
        if (bArrCopyOfRange.length != 12) {
            nl5.m7797e("iv is wrong size");
            return null;
        }
        if (bArr.length < length3 + 28) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecM9649a = rs5.m9649a(bArrCopyOfRange, 0, bArrCopyOfRange.length);
        Cipher cipherM9650b = rs5.m9650b();
        cipherM9650b.init(2, secretKeySpecM9651c, algorithmParameterSpecM9649a);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM9650b.updateAAD(bArr2);
        }
        return cipherM9650b.doFinal(bArr, i2, bArr.length - i2);
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0522cg.m1954n("plaintext is null");
            return null;
        }
        int i = this.f16512b;
        int i2 = i + 12;
        byte[] bArrM4056a = g56.m4056a(i2);
        byte[] bArrCopyOf = Arrays.copyOf(bArrM4056a, i);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM4056a, i, i2);
        byte[] bArrM10156d = m10156d(bArrCopyOf);
        if (!vc4.m10650c(2)) {
            nl5.m7797e("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        SecretKeySpec secretKeySpecM9651c = rs5.m9651c(bArrM10156d);
        byte[] bArr3 = this.f16511a;
        int length = bArr3.length + i + bArrCopyOfRange.length;
        if (bArrCopyOfRange.length != 12) {
            nl5.m7797e("iv is wrong size");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecM9649a = rs5.m9649a(bArrCopyOfRange, 0, bArrCopyOfRange.length);
        Cipher cipherM9650b = rs5.m9650b();
        cipherM9650b.init(1, secretKeySpecM9651c, algorithmParameterSpecM9649a);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM9650b.updateAAD(bArr2);
        }
        int outputSize = cipherM9650b.getOutputSize(bArr.length);
        if (outputSize > Integer.MAX_VALUE - length) {
            nl5.m7797e("plaintext too long");
            return null;
        }
        byte[] bArr4 = new byte[length + outputSize];
        if (cipherM9650b.doFinal(bArr, 0, bArr.length, bArr4, length) != outputSize) {
            nl5.m7797e("not enough data written");
            return null;
        }
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        System.arraycopy(bArrM4056a, 0, bArr4, bArr3.length, bArrM4056a.length);
        return bArr4;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m10156d(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        if (bArr.length > 12 || bArr.length < 8) {
            nl5.m7797e("invalid salt size");
            return null;
        }
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        System.arraycopy(bArr, 0, bArr3, 4, bArr.length);
        byte[] bArr4 = new byte[32];
        i76 i76Var = this.f16513c;
        System.arraycopy(i76Var.mo4837b(16, bArr2), 0, bArr4, 0, 16);
        System.arraycopy(i76Var.mo4837b(16, bArr3), 0, bArr4, 16, 16);
        return bArr4;
    }
}
