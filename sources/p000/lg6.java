package p000;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lg6 implements yk5 {

    /* JADX INFO: renamed from: e */
    public static final mw0 f9925e = new mw0(12);

    /* JADX INFO: renamed from: a */
    public final byte[] f9926a;

    /* JADX INFO: renamed from: b */
    public final i76 f9927b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f9928c;

    /* JADX INFO: renamed from: d */
    public final int f9929d;

    public lg6(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use AES-EAX in FIPS-mode.");
            throw null;
        }
        if (i != 12 && i != 16) {
            C0522cg.m1952l("IV size should be either 12 or 16 bytes");
            throw null;
        }
        this.f9929d = i;
        i15.m4769C(bArr.length);
        this.f9928c = new SecretKeySpec(bArr, "AES");
        this.f9927b = ym4.m11684Q(h76.m4442D0(f76.m3568b(bArr.length), new v45(e75.m3328a(bArr), 2)));
        this.f9926a = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static lg6 m7200c(so5 so5Var) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use AES-EAX in FIPS-mode.");
            return null;
        }
        yo5 yo5Var = so5Var.f15619j;
        if (yo5Var.f19898c != 16) {
            throw new GeneralSecurityException(n32.m7629e(yo5Var.f19898c, "AesEaxJce only supports 16 byte tag size, not "));
        }
        return new lg6(yo5Var.f19897b, ((e75) so5Var.f15620k.f17465b).m3329b(), so5Var.f15621l.m3329b());
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f9926a;
        int length2 = length - bArr3.length;
        int i = this.f9929d;
        int i2 = (length2 - i) - 16;
        if (i2 < 0) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrM7201d = m7201d(0, bArr, bArr3.length, i);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrM7201d2 = m7201d(1, bArr2, 0, bArr2.length);
        byte[] bArrM7201d3 = m7201d(2, bArr, bArr3.length + i, i2);
        int length3 = bArr.length - 16;
        byte b = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            b = (byte) (b | (((bArr[length3 + i3] ^ bArrM7201d2[i3]) ^ bArrM7201d[i3]) ^ bArrM7201d3[i3]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) f9925e.get();
        cipher.init(1, this.f9928c, new IvParameterSpec(bArrM7201d));
        return cipher.doFinal(bArr, bArr3.length + i, i2);
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f9926a;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i = this.f9929d;
        if (length > (length2 - i) - 16) {
            nl5.m7797e("plaintext too long");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i + bArr.length + 16);
        byte[] bArrM4056a = g56.m4056a(i);
        System.arraycopy(bArrM4056a, 0, bArrCopyOf, bArr3.length, i);
        byte[] bArrM7201d = m7201d(0, bArrM4056a, 0, bArrM4056a.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrM7201d2 = m7201d(1, bArr2, 0, bArr2.length);
        Cipher cipher = (Cipher) f9925e.get();
        cipher.init(1, this.f9928c, new IvParameterSpec(bArrM7201d));
        cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr3.length + i);
        byte[] bArrM7201d3 = m7201d(2, bArrCopyOf, bArr3.length + i, bArr.length);
        int length3 = bArr3.length + bArr.length + i;
        for (int i2 = 0; i2 < 16; i2++) {
            bArrCopyOf[length3 + i2] = (byte) ((bArrM7201d2[i2] ^ bArrM7201d[i2]) ^ bArrM7201d3[i2]);
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m7201d(int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3 + 16];
        bArr2[15] = (byte) i;
        System.arraycopy(bArr, i2, bArr2, 16, i3);
        return this.f9927b.mo4837b(16, bArr2);
    }
}
