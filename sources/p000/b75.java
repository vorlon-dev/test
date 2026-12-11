package p000;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b75 implements yk5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1372a;

    /* JADX INFO: renamed from: b */
    public final Object f1373b;

    /* JADX INFO: renamed from: c */
    public final Object f1374c;

    public b75(int i, byte[] bArr, byte[] bArr2) {
        this.f1372a = i;
        switch (i) {
            case 4:
                this.f1374c = new bu5(bArr, 0);
                this.f1373b = bArr2;
                break;
            default:
                this.f1374c = new bu5(bArr, 1);
                this.f1373b = bArr2;
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b75 m1338c(zo5 zo5Var) throws GeneralSecurityException {
        gp5 gp5Var = zo5Var.f20665j;
        if (gp5Var.f6064b != 12) {
            throw new GeneralSecurityException(n32.m7629e(gp5Var.f6064b, "Expected IV Size 12, got "));
        }
        if (gp5Var.f6065c == 16) {
            return new b75(((e75) zo5Var.f20666k.f17465b).m3329b(), zo5Var.f20667l);
        }
        throw new GeneralSecurityException(n32.m7629e(gp5Var.f6065c, "Expected tag Size 16, got "));
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i = this.f1372a;
        Object obj = this.f1374c;
        Object obj2 = this.f1373b;
        byte[] bArrMo1339a = null;
        switch (i) {
            case 0:
                byte[] bArr3 = (byte[]) obj2;
                if (bArr3.length == 0) {
                    return m1341d(bArr, bArr2);
                }
                if (m56.m7388b(bArr3, bArr)) {
                    return m1341d(Arrays.copyOfRange(bArr, bArr3.length, bArr.length), bArr2);
                }
                nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
                return null;
            case 1:
                yk5 yk5Var = (yk5) obj;
                byte[] bArr4 = (byte[]) obj2;
                if (bArr4.length == 0) {
                    return yk5Var.mo1339a(bArr, bArr2);
                }
                if (m56.m7388b(bArr4, bArr)) {
                    return yk5Var.mo1339a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
                }
                nl5.m7797e("wrong prefix");
                return null;
            case 2:
                Iterator it = ((o46) obj2).m7960a(bArr).iterator();
                while (it.hasNext()) {
                    try {
                        bArrMo1339a = ((nu5) it.next()).f11404a.mo1339a(bArr, bArr2);
                        return bArrMo1339a;
                    } catch (GeneralSecurityException unused) {
                    }
                }
                nl5.m7797e("decryption failed");
                return bArrMo1339a;
            case 3:
                byte[] bArr5 = (byte[]) obj2;
                if (bArr == null) {
                    C0522cg.m1954n("ciphertext is null");
                    return null;
                }
                if (bArr.length < bArr5.length + 28) {
                    nl5.m7797e("ciphertext too short");
                    return null;
                }
                if (!m56.m7388b(bArr5, bArr)) {
                    nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
                    return null;
                }
                AlgorithmParameterSpec algorithmParameterSpecM9649a = rs5.m9649a(bArr, bArr5.length, 12);
                Cipher cipherM9650b = rs5.m9650b();
                cipherM9650b.init(2, (SecretKeySpec) obj, algorithmParameterSpecM9649a);
                if (bArr2 != null && bArr2.length != 0) {
                    cipherM9650b.updateAAD(bArr2);
                }
                return cipherM9650b.doFinal(bArr, bArr5.length + 12, (bArr.length - bArr5.length) - 12);
            default:
                byte[] bArr6 = (byte[]) obj2;
                if (bArr6.length == 0) {
                    return m1342e(bArr, bArr2);
                }
                if (m56.m7388b(bArr6, bArr)) {
                    return m1342e(Arrays.copyOfRange(bArr, bArr6.length, bArr.length), bArr2);
                }
                nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
                return null;
        }
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i = this.f1372a;
        Object obj = this.f1373b;
        Object obj2 = this.f1374c;
        switch (i) {
            case 0:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrM4056a = g56.m4056a(24);
                byteBufferAllocate.put(bArrM4056a);
                ((bu5) obj2).m1193f(byteBufferAllocate, bArrM4056a, bArr, bArr2);
                byte[] bArrArray = byteBufferAllocate.array();
                byte[] bArr3 = (byte[]) obj;
                return bArr3.length == 0 ? bArrArray : vx5.m10754D(bArr3, bArrArray);
            case 1:
                byte[] bArr4 = (byte[]) obj;
                yk5 yk5Var = (yk5) obj2;
                return bArr4.length == 0 ? yk5Var.mo1340b(bArr, bArr2) : vx5.m10754D(bArr4, yk5Var.mo1340b(bArr, bArr2));
            case 2:
                byte[] bArrMo1340b = ((nu5) obj2).f11404a.mo1340b(bArr, bArr2);
                int length = bArr.length;
                return bArrMo1340b;
            case 3:
                byte[] bArr5 = (byte[]) obj;
                if (bArr == null) {
                    C0522cg.m1954n("plaintext is null");
                    return null;
                }
                byte[] bArrM4056a2 = g56.m4056a(12);
                AlgorithmParameterSpec algorithmParameterSpecM9649a = rs5.m9649a(bArrM4056a2, 0, bArrM4056a2.length);
                Cipher cipherM9650b = rs5.m9650b();
                cipherM9650b.init(1, (SecretKeySpec) obj2, algorithmParameterSpecM9649a);
                if (bArr2 != null && bArr2.length != 0) {
                    cipherM9650b.updateAAD(bArr2);
                }
                int outputSize = cipherM9650b.getOutputSize(bArr.length);
                if (outputSize > 2147483635 - bArr5.length) {
                    nl5.m7797e("plaintext too long");
                    return null;
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr5, bArr5.length + 12 + outputSize);
                System.arraycopy(bArrM4056a2, 0, bArrCopyOf, bArr5.length, 12);
                if (cipherM9650b.doFinal(bArr, 0, bArr.length, bArrCopyOf, bArr5.length + 12) == outputSize) {
                    return bArrCopyOf;
                }
                nl5.m7797e("not enough data written");
                return null;
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrM4056a3 = g56.m4056a(12);
                byteBufferAllocate2.put(bArrM4056a3);
                ((bu5) obj2).m1193f(byteBufferAllocate2, bArrM4056a3, bArr, bArr2);
                byte[] bArrArray2 = byteBufferAllocate2.array();
                byte[] bArr6 = (byte[]) obj;
                return bArr6.length == 0 ? bArrArray2 : vx5.m10754D(bArr6, bArrArray2);
        }
    }

    /* JADX INFO: renamed from: d */
    public byte[] m1341d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return ((bu5) this.f1374c).m1194h(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }

    /* JADX INFO: renamed from: e */
    public byte[] m1342e(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return ((bu5) this.f1374c).m1194h(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }

    public b75(nu5 nu5Var, o46 o46Var) {
        this.f1372a = 2;
        this.f1374c = nu5Var;
        this.f1373b = o46Var;
    }

    public b75(yk5 yk5Var, byte[] bArr) {
        this.f1372a = 1;
        this.f1374c = yk5Var;
        if (bArr.length != 0 && bArr.length != 5) {
            C0522cg.m1952l("identifier has an invalid length");
            throw null;
        }
        this.f1373b = bArr;
    }

    public b75(byte[] bArr, e75 e75Var) throws GeneralSecurityException {
        this.f1372a = 3;
        if (vc4.m10650c(2)) {
            this.f1374c = rs5.m9651c(bArr);
            this.f1373b = e75Var.m3329b();
        } else {
            nl5.m7797e("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
    }
}
