package p000;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rs5 {

    /* JADX INFO: renamed from: a */
    public static final mw0 f14993a = new mw0(5);

    /* JADX INFO: renamed from: a */
    public static AlgorithmParameterSpec m9649a(byte[] bArr, int i, int i2) {
        Integer numM7389c = m56.m7389c();
        return (numM7389c == null || numM7389c.intValue() > 19) ? new GCMParameterSpec(128, bArr, i, i2) : new IvParameterSpec(bArr, i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static Cipher m9650b() {
        return (Cipher) f14993a.get();
    }

    /* JADX INFO: renamed from: c */
    public static SecretKeySpec m9651c(byte[] bArr) {
        i15.m4769C(bArr.length);
        return new SecretKeySpec(bArr, "AES");
    }
}
