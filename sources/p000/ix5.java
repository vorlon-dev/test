package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ix5 {

    /* JADX INFO: renamed from: a */
    public static final k46 f7599a = new k46(cx5.class, new fp5(24));

    /* JADX INFO: renamed from: b */
    public static final g46 f7600b = new g46("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new dp5(25));

    /* JADX INFO: renamed from: c */
    public static final u26 f7601c = new u26(nx5.class, new bp5(25));

    /* JADX INFO: renamed from: d */
    public static final n26 f7602d = new n26("type.googleapis.com/google.crypto.tink.HpkePublicKey", new fp5(25));

    /* JADX INFO: renamed from: e */
    public static final u26 f7603e = new u26(ex5.class, new ep5(25));

    /* JADX INFO: renamed from: f */
    public static final n26 f7604f = new n26("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new bp5(26));

    /* JADX INFO: renamed from: g */
    public static final bm0 f7605g;

    /* JADX INFO: renamed from: h */
    public static final bm0 f7606h;

    /* JADX INFO: renamed from: i */
    public static final bm0 f7607i;

    static {
        kx4 kx4VarM1528E = bm0.m1528E();
        kx4VarM1528E.m6983D(mc6.DHKEM_P256_HKDF_SHA256, bx5.f1847d);
        kx4VarM1528E.m6983D(mc6.DHKEM_P384_HKDF_SHA384, bx5.f1848e);
        kx4VarM1528E.m6983D(mc6.DHKEM_P521_HKDF_SHA512, bx5.f1849f);
        kx4VarM1528E.m6983D(mc6.DHKEM_X25519_HKDF_SHA256, bx5.f1850g);
        kx4VarM1528E.m6983D(mc6.X_WING, bx5.f1851h);
        f7605g = kx4VarM1528E.m7002x();
        kx4 kx4VarM1528E2 = bm0.m1528E();
        kx4VarM1528E2.m6983D(oc6.HKDF_SHA256, ax5.f1187d);
        kx4VarM1528E2.m6983D(oc6.HKDF_SHA384, ax5.f1188e);
        kx4VarM1528E2.m6983D(oc6.HKDF_SHA512, ax5.f1189f);
        f7606h = kx4VarM1528E2.m7002x();
        kx4 kx4VarM1528E3 = bm0.m1528E();
        kx4VarM1528E3.m6983D(kc6.AES_128_GCM, zw5.f20798d);
        kx4VarM1528E3.m6983D(kc6.AES_256_GCM, zw5.f20799e);
        kx4VarM1528E3.m6983D(kc6.CHACHA20_POLY1305, zw5.f20800f);
        f7607i = kx4VarM1528E3.m7002x();
    }

    /* JADX INFO: renamed from: a */
    public static e75 m5798a(bx5 bx5Var, byte[] bArr) throws GeneralSecurityException {
        int i;
        BigInteger bigIntegerM3005u0 = dc0.m3005u0(bArr);
        byte[] bArr2 = yz5.f20163a;
        if (bx5Var == bx5.f1850g) {
            i = 32;
        } else if (bx5Var == bx5.f1847d) {
            i = 65;
        } else if (bx5Var == bx5.f1848e) {
            i = 97;
        } else if (bx5Var == bx5.f1849f) {
            i = 133;
        } else {
            if (bx5Var != bx5.f1851h) {
                nl5.m7797e("Unrecognized HPKE KEM identifier");
                return null;
            }
            i = 1216;
        }
        return e75.m3328a(dc0.m2962A0(bigIntegerM3005u0, i));
    }

    /* JADX INFO: renamed from: b */
    public static xm5 m5799b(qo5 qo5Var) {
        if (qo5Var.equals(qo5.f14285D)) {
            return xm5.f19067e;
        }
        if (qo5Var == qo5.f14283B) {
            return xm5.f19065c;
        }
        if (qo5Var == qo5.f14284C) {
            return xm5.f19068f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(qo5Var)));
    }

    /* JADX INFO: renamed from: c */
    public static cx5 m5800c(xm5 xm5Var, uc6 uc6Var) {
        qo5 qo5Var;
        lb4 lb4VarM2829b = cx5.m2829b();
        if (xm5Var.equals(xm5.f19067e)) {
            qo5Var = qo5.f14285D;
        } else if (xm5Var == xm5.f19065c) {
            qo5Var = qo5.f14283B;
        } else {
            if (xm5Var != xm5.f19068f && xm5Var != xm5.f19066d) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(xm5Var)));
            }
            qo5Var = qo5.f14284C;
        }
        lb4VarM2829b.f9773e = qo5Var;
        lb4VarM2829b.f9770b = (bx5) f7605g.m1531G(uc6Var.m10367y());
        lb4VarM2829b.f9771c = (ax5) f7606h.m1531G(uc6Var.m10366x());
        lb4VarM2829b.f9772d = (zw5) f7607i.m1531G(uc6Var.m10365t());
        return lb4VarM2829b.m7130p();
    }

    /* JADX INFO: renamed from: d */
    public static ed6 m5801d(nx5 nx5Var) {
        dd6 dd6VarM3361A = ed6.m3361A();
        dd6VarM3361A.m6826e();
        ((ed6) dd6VarM3361A.f9243b).zzf = 0;
        uc6 uc6VarM5802e = m5802e(nx5Var.f11447j);
        dd6VarM3361A.m6826e();
        ed6.m3367y((ed6) dd6VarM3361A.f9243b, uc6VarM5802e);
        byte[] bArrM3329b = nx5Var.f11448k.m3329b();
        ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
        dd6VarM3361A.m6826e();
        ed6.m3366x((ed6) dd6VarM3361A.f9243b, ah5VarM11293e);
        return (ed6) dd6VarM3361A.m6825d();
    }

    /* JADX INFO: renamed from: e */
    public static uc6 m5802e(cx5 cx5Var) {
        tc6 tc6VarM10364z = uc6.m10364z();
        mc6 mc6Var = (mc6) f7605g.m1530F(cx5Var.f3310a);
        tc6VarM10364z.m6826e();
        ((uc6) tc6VarM10364z.f9243b).zze = mc6Var.zza();
        oc6 oc6Var = (oc6) f7606h.m1530F(cx5Var.f3311b);
        tc6VarM10364z.m6826e();
        ((uc6) tc6VarM10364z.f9243b).zzf = oc6Var.zza();
        kc6 kc6Var = (kc6) f7607i.m1530F(cx5Var.f3312c);
        tc6VarM10364z.m6826e();
        ((uc6) tc6VarM10364z.f9243b).zzg = kc6Var.zza();
        return (uc6) tc6VarM10364z.m6825d();
    }
}
