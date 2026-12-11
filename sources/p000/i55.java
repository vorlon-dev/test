package p000;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i55 {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f6975a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    public static String m4822a() {
        byte[] bArr = new byte[16];
        f6975a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
