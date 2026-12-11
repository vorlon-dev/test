package io.ktor.util;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p000.C1334dx;
import p000.C2542my;
import p000.jr0;
import p000.n91;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class CryptoKt__CryptoJvmKt {
    public static final Digest Digest(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.getClass();
        return DigestImpl.m12235boximpl(DigestImpl.m12237constructorimpl(messageDigest));
    }

    public static final String generateNonce() {
        String str = (String) C1334dx.m3230b(NonceKt.getSeedChannel().mo7874b());
        return str != null ? str : generateNonceBlocking$CryptoKt__CryptoJvmKt();
    }

    private static final String generateNonceBlocking$CryptoKt__CryptoJvmKt() {
        NonceKt.ensureNonceGeneratorRunning();
        return (String) ym4.m11671D(jr0.f8629a, new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(null));
    }

    private static final byte[] getDigest$CryptoKt__CryptoJvmKt(String str, String str2, n91 n91Var) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        String str3 = (String) n91Var.invoke(str);
        Charset charset = C2542my.f10865b;
        byte[] bytes = str3.getBytes(charset);
        bytes.getClass();
        messageDigest.update(bytes);
        byte[] bytes2 = str.getBytes(charset);
        bytes2.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes2);
        bArrDigest.getClass();
        return bArrDigest;
    }

    public static final n91 getDigestFunction(final String str, final n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        return new n91() { // from class: io.ktor.util.a
            @Override // p000.n91
            public final Object invoke(Object obj) {
                return CryptoKt__CryptoJvmKt.getDigestFunction$lambda$0$CryptoKt__CryptoJvmKt(str, n91Var, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] getDigestFunction$lambda$0$CryptoKt__CryptoJvmKt(String str, n91 n91Var, String str2) {
        str2.getClass();
        return getDigest$CryptoKt__CryptoJvmKt(str2, str, n91Var);
    }

    public static final byte[] sha1(byte[] bArr) {
        bArr.getClass();
        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
        bArrDigest.getClass();
        return bArrDigest;
    }
}
