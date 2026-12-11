package p000;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x06 implements fl5 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f18646e = new byte[0];

    /* JADX INFO: renamed from: a */
    public final PublicKey f18647a;

    /* JADX INFO: renamed from: b */
    public final String f18648b;

    /* JADX INFO: renamed from: c */
    public final int f18649c;

    /* JADX INFO: renamed from: d */
    public final byte[] f18650d;

    public x06(PublicKey publicKey, String str, int i, byte[] bArr) {
        this.f18647a = publicKey;
        this.f18648b = str;
        this.f18649c = i;
        this.f18650d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static x06 m11150a(nx5 nx5Var) throws GeneralSecurityException {
        String str;
        if (!m11151b()) {
            nl5.m7797e("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
            return null;
        }
        Provider providerM4202Q = gk5.m4202Q();
        if (providerM4202Q == null) {
            nl5.m7797e("Can't use X-Wing as Conscrypt is not available");
            return null;
        }
        cx5 cx5Var = nx5Var.f11447j;
        bx5 bx5Var = cx5Var.f3310a;
        zw5 zw5Var = cx5Var.f3312c;
        ax5 ax5Var = cx5Var.f3311b;
        if (bx5Var != bx5.f1851h) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(bx5Var)));
        }
        if (ax5Var != ax5.f1187d) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(ax5Var)));
        }
        if (zw5Var == zw5.f20798d) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (zw5Var == zw5.f20799e) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (zw5Var != zw5.f20800f) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(zw5Var)));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        return new x06(KeyFactory.getInstance("XWING", providerM4202Q).generatePublic(new z06(nx5Var.f11448k.m3329b(), 1)), str, yz5.m11820a(bx5Var), nx5Var.f11449l.m3329b());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m11151b() {
        Provider providerM4202Q;
        if (!vc4.m10652e(1) || m56.m7389c() == null || m56.m7389c().intValue() < 37 || (providerM4202Q = gk5.m4202Q()) == null) {
            return false;
        }
        try {
            KeyFactory.getInstance("XWING", providerM4202Q);
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m11152c(byte[] bArr, byte[] bArr2) {
        Message messageSeal = Hpke.getInstance(this.f18648b).seal(this.f18647a, bArr2, bArr, f18646e);
        byte[] encapsulated = messageSeal.getEncapsulated();
        if (encapsulated.length == this.f18649c) {
            return vx5.m10754D(this.f18650d, encapsulated, messageSeal.getCiphertext());
        }
        C0522cg.m1953m("Encapsulated key has wrong length");
        return null;
    }
}
