package p000;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fg6 {

    /* JADX INFO: renamed from: d */
    public static final mw0 f5031d = new mw0(11);

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f5032a;

    /* JADX INFO: renamed from: b */
    public final int f5033b;

    /* JADX INFO: renamed from: c */
    public final int f5034c;

    public fg6(byte[] bArr, int i) throws GeneralSecurityException {
        if (!vc4.m10650c(2)) {
            nl5.m7797e("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        i15.m4769C(bArr.length);
        this.f5032a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f5031d.get()).getBlockSize();
        this.f5034c = blockSize;
        if (i < 12 || i > blockSize) {
            nl5.m7797e("invalid IV size");
            throw null;
        }
        this.f5033b = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m3613a(byte[] bArr, int i, int i2, byte[] bArr2, int i3, byte[] bArr3, boolean z) {
        Cipher cipher = (Cipher) f5031d.get();
        byte[] bArr4 = new byte[this.f5034c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f5033b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f5032a;
        if (z) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i, i2, bArr2, i3) == i2) {
            return;
        }
        nl5.m7797e("stored output's length does not match input's length");
    }
}
