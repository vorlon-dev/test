package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class et5 implements yk5 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f4581d = im4.m4975E("7a806c");

    /* JADX INFO: renamed from: e */
    public static final byte[] f4582e = im4.m4975E("46bb91c3c5");

    /* JADX INFO: renamed from: f */
    public static final byte[] f4583f = im4.m4975E("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: g */
    public static final byte[] f4584g = im4.m4975E("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: h */
    public static final byte[] f4585h = im4.m4975E("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: a */
    public final bp5 f4586a;

    /* JADX INFO: renamed from: b */
    public final SecretKeySpec f4587b;

    /* JADX INFO: renamed from: c */
    public final byte[] f4588c;

    public et5(byte[] bArr, byte[] bArr2, bp5 bp5Var) throws InvalidAlgorithmParameterException {
        this.f4588c = bArr2;
        i15.m4769C(bArr.length);
        this.f4587b = new SecretKeySpec(bArr, "AES");
        this.f4586a = bp5Var;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3450c(Cipher cipher) {
        try {
            byte[] bArr = f4584g;
            cipher.init(2, new SecretKeySpec(f4583f, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(f4582e);
            byte[] bArr2 = f4585h;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), f4581d);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f4588c;
        if (length < bArr3.length + 28) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        this.f4586a.getClass();
        Cipher cipherM1596e = bp5.m1596e();
        cipherM1596e.init(2, this.f4587b, new GCMParameterSpec(128, bArr, bArr3.length, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipherM1596e.updateAAD(bArr2);
        }
        return cipherM1596e.doFinal(bArr, bArr3.length + 12, (bArr.length - bArr3.length) - 12);
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        this.f4586a.getClass();
        Cipher cipherM1596e = bp5.m1596e();
        int length = bArr.length;
        byte[] bArr3 = this.f4588c;
        if (length > 2147483619 - bArr3.length) {
            nl5.m7797e("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + bArr.length + 16);
        byte[] bArrM4056a = g56.m4056a(12);
        System.arraycopy(bArrM4056a, 0, bArrCopyOf, bArr3.length, 12);
        cipherM1596e.init(1, this.f4587b, new GCMParameterSpec(128, bArrM4056a, 0, bArrM4056a.length));
        if (bArr2 != null && bArr2.length != 0) {
            cipherM1596e.updateAAD(bArr2);
        }
        int iDoFinal = cipherM1596e.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + 12);
        if (iDoFinal == bArr.length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(vc4.m10662o(iDoFinal - bArr.length, "encryption failed; AES-GCM-SIV tag must be 16 bytes, but got only ", " bytes"));
    }
}
