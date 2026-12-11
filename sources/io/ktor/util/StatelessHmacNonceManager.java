package io.ktor.util;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.C2542my;
import p000.ep3;
import p000.l91;
import p000.o74;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StatelessHmacNonceManager implements NonceManager {
    private final String algorithm;
    private final SecretKeySpec keySpec;
    private final int macLength;
    private final l91 nonceGenerator;
    private final long timeoutMillis;

    public StatelessHmacNonceManager(SecretKeySpec secretKeySpec, String str, long j, l91 l91Var) throws NoSuchAlgorithmException, InvalidKeyException {
        secretKeySpec.getClass();
        str.getClass();
        l91Var.getClass();
        this.keySpec = secretKeySpec;
        this.algorithm = str;
        this.timeoutMillis = j;
        this.nonceGenerator = l91Var;
        Mac mac = Mac.getInstance(str);
        mac.init(secretKeySpec);
        this.macLength = mac.getMacLength();
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final SecretKeySpec getKeySpec() {
        return this.keySpec;
    }

    public final l91 getNonceGenerator() {
        return this.nonceGenerator;
    }

    public final long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    @Override // io.ktor.util.NonceManager
    public Object newNonce(Continuation<? super String> continuation) throws NoSuchAlgorithmException, InvalidKeyException {
        String str = (String) this.nonceGenerator.invoke();
        long jNanoTime = System.nanoTime();
        AbstractC2606oe.m8084g(16);
        String string = Long.toString(jNanoTime, 16);
        string.getClass();
        String strM7992m1 = o74.m7992m1(16, string);
        Mac mac = Mac.getInstance(this.algorithm);
        mac.init(this.keySpec);
        byte[] bytes = (str + ':' + strM7992m1).getBytes(C2542my.f10868e);
        bytes.getClass();
        mac.update(bytes);
        byte[] bArrDoFinal = mac.doFinal();
        bArrDoFinal.getClass();
        return str + '+' + strM7992m1 + '+' + CryptoKt.hex(bArrDoFinal);
    }

    @Override // io.ktor.util.NonceManager
    public Object verifyNonce(String str, Continuation<? super Boolean> continuation) throws NoSuchAlgorithmException, InvalidKeyException {
        List listM8002w1 = o74.m8002w1(str, new char[]{'+'});
        if (listM8002w1.size() != 3) {
            return Boolean.FALSE;
        }
        String str2 = (String) listM8002w1.get(0);
        String str3 = (String) listM8002w1.get(1);
        String str4 = (String) listM8002w1.get(2);
        if (str2.length() < 8) {
            return Boolean.FALSE;
        }
        if (str4.length() != this.macLength * 2) {
            return Boolean.FALSE;
        }
        if (str3.length() != 16) {
            return Boolean.FALSE;
        }
        AbstractC2606oe.m8084g(16);
        if (TimeUnit.MILLISECONDS.toNanos(this.timeoutMillis) + Long.parseLong(str3, 16) < System.nanoTime()) {
            return Boolean.FALSE;
        }
        Mac mac = Mac.getInstance(this.algorithm);
        mac.init(this.keySpec);
        byte[] bytes = (str2 + ':' + str3).getBytes(C2542my.f10868e);
        bytes.getClass();
        mac.update(bytes);
        byte[] bArrDoFinal = mac.doFinal();
        bArrDoFinal.getClass();
        String strHex = CryptoKt.hex(bArrDoFinal);
        int iMin = Math.min(strHex.length(), str4.length());
        int i = 0;
        for (int i2 = 0; i2 < iMin; i2++) {
            if (strHex.charAt(i2) == str4.charAt(i2)) {
                i++;
            }
        }
        return Boolean.valueOf(i == this.macLength * 2);
    }

    public /* synthetic */ StatelessHmacNonceManager(SecretKeySpec secretKeySpec, String str, long j, l91 l91Var, int i, si0 si0Var) {
        this(secretKeySpec, (i & 2) != 0 ? "HmacSHA256" : str, (i & 4) != 0 ? 60000L : j, (i & 8) != 0 ? new ep3(15) : l91Var);
    }

    public /* synthetic */ StatelessHmacNonceManager(byte[] bArr, String str, long j, l91 l91Var, int i, si0 si0Var) {
        this(bArr, (i & 2) != 0 ? "HmacSHA256" : str, (i & 4) != 0 ? 60000L : j, (i & 8) != 0 ? new ep3(14) : l91Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatelessHmacNonceManager(byte[] bArr, String str, long j, l91 l91Var) {
        this(new SecretKeySpec(bArr, str), str, j, l91Var);
        bArr.getClass();
        str.getClass();
        l91Var.getClass();
    }
}
