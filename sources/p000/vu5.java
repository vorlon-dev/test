package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vu5 implements yk5 {

    /* JADX INFO: renamed from: a */
    public final byte[] f17874a;

    /* JADX INFO: renamed from: b */
    public final byte[] f17875b;

    /* JADX INFO: renamed from: c */
    public final Provider f17876c;

    public vu5(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f17874a = bArr;
        this.f17875b = bArr2;
        this.f17876c = provider;
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0522cg.m1954n("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f17875b;
        if (length < bArr3.length + 40) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, bArr3.length, bArr4, 0, 24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(st5.m9910c(this.f17874a, bArr4), "ChaCha20");
        byte[] bArr5 = new byte[12];
        System.arraycopy(bArr4, 16, bArr5, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr5);
        byte[] bArr6 = lt5.f10174d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f17876c);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, bArr3.length + 24, (bArr.length - bArr3.length) - 24);
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0522cg.m1954n("plaintext is null");
            return null;
        }
        byte[] bArrM4056a = g56.m4056a(24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(st5.m9910c(this.f17874a, bArrM4056a), "ChaCha20");
        byte[] bArr3 = new byte[12];
        System.arraycopy(bArrM4056a, 16, bArr3, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        byte[] bArr4 = lt5.f10174d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f17876c);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr5 = this.f17875b;
        if (outputSize > 2147483623 - bArr5.length) {
            nl5.m7797e("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr5, bArr5.length + 24 + outputSize);
        System.arraycopy(bArrM4056a, 0, bArrCopyOf, bArr5.length, 24);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr5.length + 24) == outputSize) {
            return bArrCopyOf;
        }
        nl5.m7797e("not enough data written");
        return null;
    }
}
