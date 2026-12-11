package p000;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v66 {
    /* JADX INFO: renamed from: a */
    public static v66 m10590a(k56 k56Var, Provider provider) throws GeneralSecurityException {
        v66 v66Var = new v66();
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Cannot use AES-CMAC in FIPS-mode.");
            return null;
        }
        try {
            Mac.getInstance("AESCMAC", provider);
            k56Var.f8965l.m3329b();
            new SecretKeySpec(((e75) k56Var.f8964k.f17465b).m3329b(), "AES");
            return v66Var;
        } catch (NoSuchAlgorithmException e) {
            throw new GeneralSecurityException("AES-CMAC not available.", e);
        }
    }
}
