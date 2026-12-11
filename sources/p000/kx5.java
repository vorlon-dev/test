package p000;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kx5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f9529a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f9530b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lw5 f9531c;

    public /* synthetic */ kx5(boolean z, String str, lw5 lw5Var) {
        this.f9529a = z;
        this.f9530b = str;
        this.f9531c = lw5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        boolean z = this.f9529a;
        String str = this.f9530b;
        lw5 lw5Var = this.f9531c;
        String str2 = (z || !y16.m11457b(str, lw5Var, true, false).f13393a) ? "not allowed" : "debug cert rejected";
        int i = 0;
        while (true) {
            if (i >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        lh0.m7228k(messageDigest);
        byte[] bArrDigest = messageDigest.digest(lw5Var.f10236c);
        int length = bArrDigest.length;
        char[] cArr = new char[length + length];
        int i2 = 0;
        for (byte b : bArrDigest) {
            char[] cArr2 = pd6.f13365b;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
            i2 += 2;
        }
        return str2 + ": pkg=" + str + ", sha256=" + new String(cArr) + ", atk=" + z + ", ver=12451000.false";
    }
}
