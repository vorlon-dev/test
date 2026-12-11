package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dw5 {
    static {
        int i = df6.f3648a;
        try {
            m3228a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3228a() throws GeneralSecurityException {
        a46 a46Var = a46.f83b;
        a46Var.m170b(eo5.f4503d);
        a46Var.m171c(eo5.f4504e);
        if (jv5.m6603a()) {
            return;
        }
        v46 v46Var = wv5.f18568a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering AES SIV is not supported in FIPS mode");
            return;
        }
        k46 k46Var = jw5.f8757a;
        y36 y36Var = y36.f19368b;
        y36Var.m11485f(jw5.f8757a);
        y36Var.m11484e(jw5.f8758b);
        y36Var.m11483d(jw5.f8759c);
        y36Var.m11482c(jw5.f8760d);
        a46Var.m171c(wv5.f18568a);
        w36 w36Var = w36.f18051b;
        HashMap map = new HashMap();
        map.put("AES256_SIV", hw5.f6835a);
        wx4 wx4VarM11766b = yv5.m11766b();
        wx4VarM11766b.m11112C(64);
        wx4VarM11766b.f18596c = zm5.f20633H;
        map.put("AES256_SIV_RAW", wx4VarM11766b.m11111B());
        w36Var.m10840b(Collections.unmodifiableMap(map));
        t36.f15842b.m9937a(wv5.f18570c, yv5.class);
        p36.f13117b.m8732b(wv5.f18571d, yv5.class);
        j26.f8132d.m6236c(wv5.f18569b, true);
    }
}
