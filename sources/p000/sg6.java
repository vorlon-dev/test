package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sg6 implements gl5 {

    /* JADX INFO: renamed from: a */
    public final ECPrivateKey f15441a;

    /* JADX INFO: renamed from: b */
    public final f55 f15442b;

    /* JADX INFO: renamed from: c */
    public final String f15443c;

    /* JADX INFO: renamed from: d */
    public final byte[] f15444d;

    /* JADX INFO: renamed from: e */
    public final ug6 f15445e;

    /* JADX INFO: renamed from: f */
    public final py5 f15446f;

    /* JADX INFO: renamed from: g */
    public final byte[] f15447g;

    public sg6(ECPrivateKey eCPrivateKey, byte[] bArr, String str, ug6 ug6Var, py5 py5Var, byte[] bArr2) {
        this.f15441a = eCPrivateKey;
        f55 f55Var = new f55(18);
        f55Var.f4841b = eCPrivateKey;
        this.f15442b = f55Var;
        this.f15444d = bArr;
        this.f15443c = str;
        this.f15445e = ug6Var;
        this.f15446f = py5Var;
        this.f15447g = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static sg6 m9844b(yw5 yw5Var) throws NoSuchAlgorithmException {
        bm0 bm0Var = qg6.f14148a;
        dx5 dx5Var = yw5Var.f20100j;
        vg6 vg6Var = (vg6) bm0Var.m1530F(dx5Var.f3951j.f19251a);
        byte[] bArrM3009z0 = dc0.m3009z0((BigInteger) yw5Var.f20101k.f9110b);
        ECPrivateKey eCPrivateKey = (ECPrivateKey) ((KeyFactory) wg6.f18314f.f18315a.zza("EC")).generatePrivate(new ECPrivateKeySpec(dc0.m3005u0(bArrM3009z0), pd6.m8851X(vg6Var)));
        byte[] bArrM3329b = new byte[0];
        xw5 xw5Var = dx5Var.f3951j;
        e75 e75Var = xw5Var.f19256f;
        if (e75Var != null) {
            bArrM3329b = e75Var.m3329b();
        }
        return new sg6(eCPrivateKey, bArrM3329b, qg6.m9214a(xw5Var.f19252b), (ug6) qg6.f14149b.m1530F(xw5Var.f19253c), q65.m9065E(xw5Var), ((jy5) yw5Var.mo3479D0()).mo3236D0().m3329b());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x0089  */
    /* JADX WARN: Code duplicated, block: B:19:0x008e  */
    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c9 A[LOOP:0: B:22:0x00b7->B:24:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x00db  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d2 A[SYNTHETIC] */
    @Override // p000.gl5
    /* JADX INFO: renamed from: a */
    public final byte[] mo3267a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int i2;
        py5 py5Var;
        int iZza;
        byte[] bArrM10754D;
        String str;
        Mac mac;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArrDoFinal;
        int length;
        byte[] bArr5 = this.f15447g;
        if (!m56.m7388b(bArr5, bArr)) {
            nl5.m7797e("Invalid ciphertext (output prefix mismatch)");
            return null;
        }
        int length2 = bArr5.length;
        int iM8847T = pd6.m8847T(this.f15441a.getParams().getCurve());
        ug6 ug6Var = this.f15445e;
        int iOrdinal = ug6Var.ordinal();
        int i3 = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    nl5.m7797e("unknown EC point format");
                    return null;
                }
                i = iM8847T * 2;
            }
            i2 = i + length2;
            if (bArr.length >= i2) {
                nl5.m7797e("ciphertext too short");
                return null;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i2);
            py5Var = this.f15446f;
            iZza = py5Var.zza();
            ECPrivateKey eCPrivateKey = (ECPrivateKey) this.f15442b.f4841b;
            ECParameterSpec params = eCPrivateKey.getParams();
            bArrM10754D = vx5.m10754D(bArrCopyOfRange, pd6.m8865f0(eCPrivateKey, (ECPublicKey) ((KeyFactory) wg6.f18314f.f18315a.zza("EC")).generatePublic(new ECPublicKeySpec(pd6.m8852Y(params.getCurve(), ug6Var, bArrCopyOfRange), params))));
            zg6 zg6Var = wg6.f18311c.f18315a;
            str = this.f15443c;
            mac = (Mac) zg6Var.zza(str);
            if (iZza <= mac.getMacLength() * 255) {
                nl5.m7797e("size too large");
                return null;
            }
            bArr3 = this.f15444d;
            if (bArr3.length == 0) {
                mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
            } else {
                mac.init(new SecretKeySpec(bArr3, str));
            }
            byte[] bArrDoFinal2 = mac.doFinal(bArrM10754D);
            bArr4 = new byte[iZza];
            mac.init(new SecretKeySpec(bArrDoFinal2, str));
            bArrDoFinal = new byte[0];
            length = 0;
            while (true) {
                mac.update(bArrDoFinal);
                mac.update((byte[]) null);
                mac.update((byte) i3);
                bArrDoFinal = mac.doFinal();
                if (bArrDoFinal.length + length < iZza) {
                    System.arraycopy(bArrDoFinal, 0, bArr4, length, iZza - length);
                    return py5Var.mo9013b(i2, bArr4, bArr);
                }
                System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
                length += bArrDoFinal.length;
                i3++;
            }
        } else {
            iM8847T *= 2;
        }
        i = iM8847T + 1;
        i2 = i + length2;
        if (bArr.length >= i2) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length2, i2);
        py5Var = this.f15446f;
        iZza = py5Var.zza();
        ECPrivateKey eCPrivateKey2 = (ECPrivateKey) this.f15442b.f4841b;
        ECParameterSpec params2 = eCPrivateKey2.getParams();
        bArrM10754D = vx5.m10754D(bArrCopyOfRange2, pd6.m8865f0(eCPrivateKey2, (ECPublicKey) ((KeyFactory) wg6.f18314f.f18315a.zza("EC")).generatePublic(new ECPublicKeySpec(pd6.m8852Y(params2.getCurve(), ug6Var, bArrCopyOfRange2), params2))));
        zg6 zg6Var2 = wg6.f18311c.f18315a;
        str = this.f15443c;
        mac = (Mac) zg6Var2.zza(str);
        if (iZza <= mac.getMacLength() * 255) {
            nl5.m7797e("size too large");
            return null;
        }
        bArr3 = this.f15444d;
        if (bArr3.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr3, str));
        }
        byte[] bArrDoFinal3 = mac.doFinal(bArrM10754D);
        bArr4 = new byte[iZza];
        mac.init(new SecretKeySpec(bArrDoFinal3, str));
        bArrDoFinal = new byte[0];
        length = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update((byte[]) null);
            mac.update((byte) i3);
            bArrDoFinal = mac.doFinal();
            if (bArrDoFinal.length + length < iZza) {
                System.arraycopy(bArrDoFinal, 0, bArr4, length, iZza - length);
                return py5Var.mo9013b(i2, bArr4, bArr);
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i3++;
        }
    }
}
