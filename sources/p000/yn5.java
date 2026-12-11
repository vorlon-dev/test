package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yn5 {
    static {
        int i = df6.f3648a;
        try {
            m11723a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m11723a() {
        a46 a46Var = a46.f83b;
        a46Var.m170b(eo5.f4501b);
        a46Var.m171c(eo5.f4502c);
        f66.m3562a();
        int i = lo5.f10119e;
        if (!vc4.m10650c(i)) {
            nl5.m7797e("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        y36 y36Var = y36.f19368b;
        y36Var.m11485f(u30.f16706Q);
        y36Var.m11484e(u30.f16707R);
        y36Var.m11483d(u30.f16708S);
        y36Var.m11482c(u30.f16709T);
        a46Var.m171c(lo5.f10115a);
        w36 w36Var = w36.f18051b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", qq5.f14338e);
        C0017ab c0017abM9626b = ro5.m9626b();
        c0017abM9626b.m297l(16);
        c0017abM9626b.m300p(32);
        c0017abM9626b.m307w(16);
        c0017abM9626b.m304t(16);
        qo5 qo5Var = qo5.f14292e;
        c0017abM9626b.f183e = qo5Var;
        po5 po5Var = po5.f13572e;
        c0017abM9626b.f184f = po5Var;
        map.put("AES128_CTR_HMAC_SHA256_RAW", c0017abM9626b.m295j());
        map.put("AES256_CTR_HMAC_SHA256", qq5.f14339f);
        C0017ab c0017abM9626b2 = ro5.m9626b();
        c0017abM9626b2.m297l(32);
        c0017abM9626b2.m300p(32);
        c0017abM9626b2.m307w(32);
        c0017abM9626b2.m304t(16);
        c0017abM9626b2.f183e = qo5Var;
        c0017abM9626b2.f184f = po5Var;
        map.put("AES256_CTR_HMAC_SHA256_RAW", c0017abM9626b2.m295j());
        w36Var.m10840b(Collections.unmodifiableMap(map));
        t36 t36Var = t36.f15842b;
        t36Var.m9937a(lo5.f10117c, ro5.class);
        p36 p36Var = p36.f13117b;
        p36Var.m8732b(lo5.f10118d, ro5.class);
        j26 j26Var = j26.f8132d;
        j26Var.m6235b(lo5.f10116b, i, true);
        int i2 = cp5.f3204e;
        if (!vc4.m10650c(i2)) {
            nl5.m7797e("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        y36Var.m11485f(dc0.f3578d);
        y36Var.m11484e(dc0.f3579e);
        y36Var.m11483d(dc0.f3580f);
        y36Var.m11482c(dc0.f3581g);
        a46Var.m171c(cp5.f3200a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", qq5.f14334a);
        lb4 lb4VarM4239b = gp5.m4239b();
        lb4VarM4239b.m7132r();
        lb4VarM4239b.m7134t(16);
        lb4VarM4239b.m7136v();
        zm5 zm5Var = zm5.f20641y;
        lb4VarM4239b.f9773e = zm5Var;
        map2.put("AES128_GCM_RAW", lb4VarM4239b.m7129o());
        map2.put("AES256_GCM", qq5.f14335b);
        lb4 lb4VarM4239b2 = gp5.m4239b();
        lb4VarM4239b2.m7132r();
        lb4VarM4239b2.m7134t(32);
        lb4VarM4239b2.m7136v();
        lb4VarM4239b2.f9773e = zm5Var;
        map2.put("AES256_GCM_RAW", lb4VarM4239b2.m7129o());
        w36Var.m10840b(Collections.unmodifiableMap(map2));
        t36Var.m9937a(cp5.f3202c, gp5.class);
        p36Var.m8732b(cp5.f3203d, gp5.class);
        j26Var.m6235b(cp5.f3201b, i2, true);
        if (jv5.m6603a()) {
            return;
        }
        v46 v46Var = xo5.f19098a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(AbstractC2606oe.f11767j);
        y36Var.m11484e(AbstractC2606oe.f11768k);
        y36Var.m11483d(AbstractC2606oe.f11769l);
        y36Var.m11482c(AbstractC2606oe.f11770m);
        a46Var.m171c(xo5.f19098a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", qq5.f14336c);
        by3 by3VarM11732b = yo5.m11732b();
        by3VarM11732b.m1707x(16);
        by3VarM11732b.m1682A(16);
        by3VarM11732b.m1686E();
        ll5 ll5Var = ll5.f10060w;
        by3VarM11732b.f1866d = ll5Var;
        map3.put("AES128_EAX_RAW", by3VarM11732b.m1706w());
        map3.put("AES256_EAX", qq5.f14337d);
        by3 by3VarM11732b2 = yo5.m11732b();
        by3VarM11732b2.m1707x(16);
        by3VarM11732b2.m1682A(32);
        by3VarM11732b2.m1686E();
        by3VarM11732b2.f1866d = ll5Var;
        map3.put("AES256_EAX_RAW", by3VarM11732b2.m1706w());
        w36Var.m10840b(Collections.unmodifiableMap(map3));
        p36Var.m8732b(xo5.f19100c, yo5.class);
        j26Var.m6236c(xo5.f19099b, true);
        v46 v46Var2 = jp5.f8608a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(lh0.f9940g);
        y36Var.m11484e(lh0.f9941h);
        y36Var.m11483d(lh0.f9942i);
        y36Var.m11482c(lh0.f9943j);
        HashMap map4 = new HashMap();
        bm0 bm0VarM7544b = mp5.m7544b();
        bm0VarM7544b.m1537M(16);
        po5 po5Var2 = po5.f13573f;
        bm0VarM7544b.f1637c = po5Var2;
        map4.put("AES128_GCM_SIV", bm0VarM7544b.m1534J());
        bm0 bm0VarM7544b2 = mp5.m7544b();
        bm0VarM7544b2.m1537M(16);
        po5 po5Var3 = po5.f13575w;
        bm0VarM7544b2.f1637c = po5Var3;
        map4.put("AES128_GCM_SIV_RAW", bm0VarM7544b2.m1534J());
        bm0 bm0VarM7544b3 = mp5.m7544b();
        bm0VarM7544b3.m1537M(32);
        bm0VarM7544b3.f1637c = po5Var2;
        map4.put("AES256_GCM_SIV", bm0VarM7544b3.m1534J());
        bm0 bm0VarM7544b4 = mp5.m7544b();
        bm0VarM7544b4.m1537M(32);
        bm0VarM7544b4.f1637c = po5Var3;
        map4.put("AES256_GCM_SIV_RAW", bm0VarM7544b4.m1534J());
        w36Var.m10840b(Collections.unmodifiableMap(map4));
        t36Var.m9937a(jp5.f8610c, mp5.class);
        p36Var.m8732b(jp5.f8609b, mp5.class);
        a46Var.m171c(jp5.f8608a);
        j26Var.m6236c(jp5.f8611d, true);
        v46 v46Var3 = op5.f12830a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(jd1.f8349v);
        y36Var.m11484e(jd1.f8350w);
        y36Var.m11483d(jd1.f8351x);
        y36Var.m11482c(jd1.f8352y);
        a46Var.m171c(op5.f12830a);
        p36Var.m8732b(op5.f12831b, pp5.class);
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", new pp5(qo5.f14295w));
        map5.put("CHACHA20_POLY1305_RAW", new pp5(qo5.f14297y));
        w36Var.m10840b(Collections.unmodifiableMap(map5));
        j26Var.m6236c(op5.f12832c, true);
        v46 v46Var4 = wp5.f18500a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(vx5.f17946f);
        y36Var.m11484e(vx5.f17947g);
        y36Var.m11483d(vx5.f17948h);
        y36Var.m11482c(vx5.f17949i);
        a46Var.m171c(wp5.f18500a);
        p36Var.m8732b(wp5.f18502c, gq5.class);
        j26Var.m6236c(wp5.f18501b, true);
        w26 w26Var = aq5.f1058a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(g36.f5584d);
        y36Var.m11484e(g36.f5585e);
        y36Var.m11483d(g36.f5586f);
        y36Var.m11482c(g36.f5587g);
        p36Var.m8732b(aq5.f1059b, mq5.class);
        a46Var.m171c(aq5.f1060c);
        j26Var.m6236c(aq5.f1058a, true);
        v46 v46Var5 = tr5.f16465a;
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        y36Var.m11485f(yk3.f19813g);
        y36Var.m11484e(yk3.f19814h);
        y36Var.m11483d(yk3.f19815i);
        y36Var.m11482c(yk3.f19816j);
        a46Var.m171c(tr5.f16465a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", new wr5(ll5.f10063z));
        map6.put("XCHACHA20_POLY1305_RAW", new wr5(ll5.f10050B));
        w36Var.m10840b(Collections.unmodifiableMap(map6));
        p36Var.m8732b(tr5.f16468d, wr5.class);
        t36Var.m9937a(tr5.f16467c, wr5.class);
        j26Var.m6236c(tr5.f16466b, true);
        y36Var.m11485f(t93.f15962d);
        y36Var.m11484e(t93.f15963e);
        y36Var.m11483d(t93.f15964f);
        y36Var.m11482c(t93.f15965g);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", qq5.f14340g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", qq5.f14341h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", qq5.f14342i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", qq5.f14343j);
        w36Var.m10840b(Collections.unmodifiableMap(map7));
        a46Var.m171c(pd6.f13369f);
        p36Var.m8732b(pd6.f13368e, lr5.class);
    }
}
