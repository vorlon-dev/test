package p000;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j16 {

    /* JADX INFO: renamed from: a */
    public static final Object f8113a = new Object();

    /* JADX INFO: renamed from: a */
    public static g16 m6226a(String str) throws GeneralSecurityException {
        g16 g16Var;
        try {
            synchronized (f8113a) {
                try {
                    g16Var = new g16(i15.m4767A(str));
                    byte[] bArrM4056a = g56.m4056a(10);
                    byte[] bArr = new byte[0];
                    if (!Arrays.equals(bArrM4056a, g16Var.mo1339a(g16Var.mo1340b(bArrM4056a, bArr), bArr))) {
                        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return g16Var;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6227b(String str) {
        synchronized (f8113a) {
            try {
                String strM4767A = i15.m4767A(str);
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    if (keyStore.containsAlias(strM4767A)) {
                        return false;
                    }
                    KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strM4767A, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(keyGenParameterSpecBuild);
                    keyGenerator.generateKey();
                    return true;
                } catch (IOException e) {
                    throw new GeneralSecurityException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
