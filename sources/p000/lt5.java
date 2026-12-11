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
public final class lt5 implements yk5 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f10174d = im4.m4975E("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* JADX INFO: renamed from: e */
    public static final byte[] f10175e = im4.m4975E("070000004041424344454647");

    /* JADX INFO: renamed from: f */
    public static final byte[] f10176f = im4.m4975E("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f10177a;

    /* JADX INFO: renamed from: b */
    public final byte[] f10178b;

    /* JADX INFO: renamed from: c */
    public final Provider f10179c;

    public lt5(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f10177a = new SecretKeySpec(bArr, "ChaCha20");
        this.f10178b = bArr2;
        this.f10179c = provider;
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m7304c() {
        Cipher cipher = (Cipher) wg6.f18310b.f18315a.zza("ChaCha20-Poly1305");
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f10175e);
            byte[] bArr = f10174d;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f10176f;
            if (cipher.doFinal(bArr2).length == 0) {
                cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
                if (cipher.doFinal(bArr2).length == 0) {
                    return cipher;
                }
            }
        } catch (GeneralSecurityException unused) {
        }
        nl5.m7797e("JCE does not support algorithm: ChaCha20-Poly1305");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7305d() {
        try {
            m7304c();
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0522cg.m1954n("ciphertext is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f10178b;
        if (length < bArr3.length + 28) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, bArr3.length, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f10179c);
        cipher.init(2, this.f10177a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, bArr3.length + 12, (bArr.length - bArr3.length) - 12);
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C0522cg.m1954n("plaintext is null");
            return null;
        }
        byte[] bArrM4056a = g56.m4056a(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrM4056a);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.f10179c);
        cipher.init(1, this.f10177a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr3 = this.f10178b;
        if (outputSize > 2147483635 - bArr3.length) {
            nl5.m7797e("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + outputSize);
        System.arraycopy(bArrM4056a, 0, bArrCopyOf, bArr3.length, 12);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + 12) == outputSize) {
            return bArrCopyOf;
        }
        nl5.m7797e("not enough data written");
        return null;
    }
}
