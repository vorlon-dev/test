package p000;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u83 {

    /* JADX INFO: renamed from: a */
    public static final u83 f16831a = new u83();

    /* JADX INFO: renamed from: b */
    public static final rm3 f16832b = new rm3("^[a-f0-9]{64}$");

    private u83() {
    }

    /* JADX INFO: renamed from: a */
    public static String m10335a(String str) {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(C2542my.f10865b);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return AbstractC2606oe.m8057L(bArrDigest, "", t83.f15946a, 30);
    }
}
