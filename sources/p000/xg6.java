package p000;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xg6 implements yk5 {

    /* JADX INFO: renamed from: a */
    public final fg6 f18964a;

    /* JADX INFO: renamed from: b */
    public final v65 f18965b;

    /* JADX INFO: renamed from: c */
    public final int f18966c;

    /* JADX INFO: renamed from: d */
    public final byte[] f18967d;

    public xg6(fg6 fg6Var, v65 v65Var, int i, byte[] bArr) {
        this.f18964a = fg6Var;
        this.f18965b = v65Var;
        this.f18966c = i;
        this.f18967d = bArr;
    }

    /* JADX INFO: renamed from: c */
    public static xg6 m11297c(ho5 ho5Var) {
        byte[] bArrM3329b = ((e75) ho5Var.f6736k.f17465b).m3329b();
        ro5 ro5Var = ho5Var.f6735j;
        fg6 fg6Var = new fg6(bArrM3329b, ro5Var.f14927c);
        u96 u96Var = new u96("HMAC".concat(String.valueOf(ro5Var.f14930f)), new SecretKeySpec(((e75) ho5Var.f6737l.f17465b).m3329b(), "HMAC"));
        int i = ro5Var.f14928d;
        return new xg6(fg6Var, new v65(u96Var, i), i, ho5Var.f6738m.m3329b());
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: a */
    public final byte[] mo1339a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f18967d;
        int length2 = bArr3.length;
        int i = this.f18966c;
        if (length < length2 + i) {
            nl5.m7797e("Decryption failed (ciphertext too short).");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr3.length, bArr.length - i);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        if (!MessageDigest.isEqual(this.f18965b.m10589a(vx5.m10754D(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))), bArrCopyOfRange2)) {
            nl5.m7797e("invalid MAC");
        }
        int length3 = bArrCopyOfRange.length;
        fg6 fg6Var = this.f18964a;
        int i2 = fg6Var.f5033b;
        if (length3 < i2) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        byte[] bArr4 = new byte[i2];
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 0, i2);
        int length4 = bArrCopyOfRange.length;
        int i3 = fg6Var.f5033b;
        byte[] bArr5 = new byte[length4 - i3];
        fg6Var.m3613a(bArrCopyOfRange, i3, bArrCopyOfRange.length - i3, bArr5, 0, bArr4, false);
        return bArr5;
    }

    @Override // p000.yk5
    /* JADX INFO: renamed from: b */
    public final byte[] mo1340b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        fg6 fg6Var = this.f18964a;
        int i = fg6Var.f5033b;
        int i2 = Integer.MAX_VALUE - i;
        if (length > i2) {
            throw new GeneralSecurityException(n32.m7629e(i2, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[bArr.length + i];
        byte[] bArrM4056a = g56.m4056a(i);
        System.arraycopy(bArrM4056a, 0, bArr3, 0, i);
        fg6Var.m3613a(bArr, 0, bArr.length, bArr3, fg6Var.f5033b, bArrM4056a, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return vx5.m10754D(this.f18967d, bArr3, this.f18965b.m10589a(vx5.m10754D(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }
}
