package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f66 {
    static {
        int i = df6.f3648a;
        try {
            m3562a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3562a() throws GeneralSecurityException {
        a46 a46Var = a46.f83b;
        a46Var.m170b(eo5.f4510k);
        a46Var.m171c(eo5.f4511l);
        a46Var.m170b(eo5.f4509j);
        int i = z56.f20356f;
        if (!vc4.m10650c(i)) {
            nl5.m7797e("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        bm0 bm0Var = w66.f18089a;
        y36 y36Var = y36.f19368b;
        y36Var.m11485f(w66.f18090b);
        y36Var.m11484e(w66.f18091c);
        y36Var.m11483d(w66.f18092d);
        y36Var.m11482c(w66.f18093e);
        a46Var.m171c(z56.f20351a);
        a46Var.m171c(z56.f20352b);
        w36 w36Var = w36.f18051b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", k66.f8980a);
        lb4 lb4VarM2910b = d66.m2910b();
        lb4VarM2910b.f9770b = 32;
        lb4VarM2910b.f9771c = 16;
        ll5 ll5Var = ll5.f10054F;
        lb4VarM2910b.f9773e = ll5Var;
        c66 c66Var = c66.f2071d;
        lb4VarM2910b.f9772d = c66Var;
        map.put("HMAC_SHA256_128BITTAG_RAW", lb4VarM2910b.m7131q());
        lb4 lb4VarM2910b2 = d66.m2910b();
        lb4VarM2910b2.f9770b = 32;
        lb4VarM2910b2.f9771c = 32;
        ll5 ll5Var2 = ll5.f10051C;
        lb4VarM2910b2.f9773e = ll5Var2;
        lb4VarM2910b2.f9772d = c66Var;
        map.put("HMAC_SHA256_256BITTAG", lb4VarM2910b2.m7131q());
        lb4 lb4VarM2910b3 = d66.m2910b();
        lb4VarM2910b3.f9770b = 32;
        lb4VarM2910b3.f9771c = 32;
        lb4VarM2910b3.f9773e = ll5Var;
        lb4VarM2910b3.f9772d = c66Var;
        map.put("HMAC_SHA256_256BITTAG_RAW", lb4VarM2910b3.m7131q());
        lb4 lb4VarM2910b4 = d66.m2910b();
        lb4VarM2910b4.f9770b = 64;
        lb4VarM2910b4.f9771c = 16;
        lb4VarM2910b4.f9773e = ll5Var2;
        c66 c66Var2 = c66.f2073f;
        lb4VarM2910b4.f9772d = c66Var2;
        map.put("HMAC_SHA512_128BITTAG", lb4VarM2910b4.m7131q());
        lb4 lb4VarM2910b5 = d66.m2910b();
        lb4VarM2910b5.f9770b = 64;
        lb4VarM2910b5.f9771c = 16;
        lb4VarM2910b5.f9773e = ll5Var;
        lb4VarM2910b5.f9772d = c66Var2;
        map.put("HMAC_SHA512_128BITTAG_RAW", lb4VarM2910b5.m7131q());
        lb4 lb4VarM2910b6 = d66.m2910b();
        lb4VarM2910b6.f9770b = 64;
        lb4VarM2910b6.f9771c = 32;
        lb4VarM2910b6.f9773e = ll5Var2;
        lb4VarM2910b6.f9772d = c66Var2;
        map.put("HMAC_SHA512_256BITTAG", lb4VarM2910b6.m7131q());
        lb4 lb4VarM2910b7 = d66.m2910b();
        lb4VarM2910b7.f9770b = 64;
        lb4VarM2910b7.f9771c = 32;
        lb4VarM2910b7.f9773e = ll5Var;
        lb4VarM2910b7.f9772d = c66Var2;
        map.put("HMAC_SHA512_256BITTAG_RAW", lb4VarM2910b7.m7131q());
        map.put("HMAC_SHA512_512BITTAG", k66.f8981b);
        lb4 lb4VarM2910b8 = d66.m2910b();
        lb4VarM2910b8.f9770b = 64;
        lb4VarM2910b8.f9771c = 64;
        lb4VarM2910b8.f9773e = ll5Var;
        lb4VarM2910b8.f9772d = c66Var2;
        map.put("HMAC_SHA512_512BITTAG_RAW", lb4VarM2910b8.m7131q());
        w36Var.m10840b(Collections.unmodifiableMap(map));
        p36 p36Var = p36.f13117b;
        p36Var.m8732b(z56.f20355e, d66.class);
        t36.f15842b.m9937a(z56.f20354d, d66.class);
        j26 j26Var = j26.f8132d;
        j26Var.m6235b(z56.f20353c, i, true);
        if (jv5.m6603a()) {
            return;
        }
        no5 no5Var = q56.f13861a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(pd6.f13370g);
        y36Var.m11484e(pd6.f13371h);
        y36Var.m11483d(pd6.f13372i);
        y36Var.m11482c(pd6.f13373j);
        p36Var.m8732b(q56.f13861a, w56.class);
        a46Var.m171c(q56.f13862b);
        a46Var.m171c(q56.f13863c);
        HashMap map2 = new HashMap();
        w56 w56Var = k66.f8982c;
        map2.put("AES_CMAC", w56Var);
        map2.put("AES256_CMAC", w56Var);
        o36 o36VarM10841b = w56.m10841b();
        o36VarM10841b.m7955e(32);
        o36VarM10841b.m7956f(16);
        o36VarM10841b.f11582c = qo5.f14289H;
        map2.put("AES256_CMAC_RAW", o36VarM10841b.m7953c());
        w36Var.m10840b(Collections.unmodifiableMap(map2));
        j26Var.m6236c(q56.f13864d, true);
    }
}
