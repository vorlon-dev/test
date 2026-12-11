package p000;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v06 implements gl5 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f17396e = new byte[0];

    /* JADX INFO: renamed from: f */
    public static final byte[] f17397f;

    /* JADX INFO: renamed from: g */
    public static final byte[] f17398g;

    /* JADX INFO: renamed from: a */
    public final PrivateKey f17399a;

    /* JADX INFO: renamed from: b */
    public final String f17400b;

    /* JADX INFO: renamed from: c */
    public final int f17401c;

    /* JADX INFO: renamed from: d */
    public final byte[] f17402d;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f17397f = "Workload".getBytes(charset);
        f17398g = "ContextInfo".getBytes(charset);
    }

    public v06(PrivateKey privateKey, String str, int i, byte[] bArr) {
        this.f17399a = privateKey;
        this.f17400b = str;
        this.f17401c = i;
        this.f17402d = bArr;
    }

    @Override // p000.gl5
    /* JADX INFO: renamed from: a */
    public final byte[] mo3267a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f17402d;
        int length = bArr3.length + this.f17401c;
        if (bArr.length < length) {
            nl5.m7797e("Ciphertext is too short");
            return null;
        }
        if (!m56.m7388b(bArr3, bArr)) {
            nl5.m7797e("Invalid ciphertext (output prefix mismatch)");
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr3.length, length);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length, bArr.length);
        return Hpke.getInstance(this.f17400b).open(this.f17399a, bArr2, new Message(bArrCopyOfRange, bArrCopyOfRange2), f17396e);
    }
}
