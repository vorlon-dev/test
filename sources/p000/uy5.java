package p000;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uy5 {

    /* JADX INFO: renamed from: a */
    public static final k46 f17364a = new k46(xw5.class, new fp5(27));

    /* JADX INFO: renamed from: b */
    public static final g46 f17365b = new g46("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new dp5(28));

    /* JADX INFO: renamed from: c */
    public static final u26 f17366c = new u26(dx5.class, new bp5(28));

    /* JADX INFO: renamed from: d */
    public static final n26 f17367d = new n26("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new fp5(28));

    /* JADX INFO: renamed from: e */
    public static final u26 f17368e = new u26(yw5.class, new ep5(28));

    /* JADX INFO: renamed from: f */
    public static final n26 f17369f = new n26("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new bp5(29));

    /* JADX INFO: renamed from: g */
    public static final bm0 f17370g;

    /* JADX INFO: renamed from: h */
    public static final bm0 f17371h;

    /* JADX INFO: renamed from: i */
    public static final bm0 f17372i;

    static {
        kx4 kx4VarM1528E = bm0.m1528E();
        kx4VarM1528E.m6983D(wb6.SHA1, uw5.f17321b);
        kx4VarM1528E.m6983D(wb6.SHA224, uw5.f17322c);
        kx4VarM1528E.m6983D(wb6.SHA256, uw5.f17323d);
        kx4VarM1528E.m6983D(wb6.SHA384, uw5.f17324e);
        kx4VarM1528E.m6983D(wb6.SHA512, uw5.f17325f);
        f17370g = kx4VarM1528E.m7002x();
        kx4 kx4VarM1528E2 = bm0.m1528E();
        kx4VarM1528E2.m6983D(mb6.NIST_P256, vw5.f17924b);
        kx4VarM1528E2.m6983D(mb6.NIST_P384, vw5.f17925c);
        kx4VarM1528E2.m6983D(mb6.NIST_P521, vw5.f17926d);
        kx4VarM1528E2.m6983D(mb6.CURVE25519, vw5.f17927e);
        f17371h = kx4VarM1528E2.m7002x();
        kx4 kx4VarM1528E3 = bm0.m1528E();
        kx4VarM1528E3.m6983D(ka6.UNCOMPRESSED, ww5.f18581c);
        kx4VarM1528E3.m6983D(ka6.COMPRESSED, ww5.f18580b);
        kx4VarM1528E3.m6983D(ka6.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, ww5.f18582d);
        f17372i = kx4VarM1528E3.m7002x();
    }

    /* JADX INFO: renamed from: a */
    public static int m10535a(vw5 vw5Var) {
        if (vw5.f17924b == vw5Var) {
            return 33;
        }
        if (vw5.f17925c == vw5Var) {
            return 49;
        }
        if (vw5.f17926d == vw5Var) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(vw5Var)));
    }

    /* JADX INFO: renamed from: b */
    public static xm5 m10536b(po5 po5Var) {
        if (po5Var.equals(po5.f13567B)) {
            return xm5.f19067e;
        }
        if (po5Var == po5.f13578z) {
            return xm5.f19065c;
        }
        if (po5Var == po5.f13566A) {
            return xm5.f19068f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(po5Var)));
    }

    /* JADX INFO: renamed from: c */
    public static xw5 m10537c(xm5 xm5Var, ta6 ta6Var) {
        po5 po5Var;
        md6 md6VarM8036t = od6.m8036t();
        md6VarM8036t.m7469g(ta6Var.m10004x().m4891w().m8045C());
        md6VarM8036t.m7471i(4);
        md6VarM8036t.m7470h(ta6Var.m10004x().m4891w().m8044B());
        od6 od6Var = (od6) md6VarM8036t.m6825d();
        C0017ab c0017abM11426b = xw5.m11426b();
        if (xm5Var.equals(xm5.f19067e)) {
            po5Var = po5.f13567B;
        } else if (xm5Var == xm5.f19065c) {
            po5Var = po5.f13578z;
        } else {
            if (xm5Var != xm5.f19068f && xm5Var != xm5.f19066d) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(xm5Var)));
            }
            po5Var = po5.f13566A;
        }
        c0017abM11426b.f183e = po5Var;
        c0017abM11426b.f179a = (vw5) f17371h.m1531G(ta6Var.m10002A().m4124y());
        c0017abM11426b.f180b = (uw5) f17370g.m1531G(ta6Var.m10002A().m4125z());
        c0017abM11426b.m298n(jd1.m6432i0(od6Var.m9843c()));
        e75 e75VarM3328a = e75.m3328a(ta6Var.m10002A().m4123A().m11296m());
        if (e75VarM3328a.f4142a.length == 0) {
            c0017abM11426b.f184f = null;
        } else {
            c0017abM11426b.f184f = e75VarM3328a;
        }
        if (!ta6Var.m10002A().m4124y().equals(mb6.CURVE25519)) {
            c0017abM11426b.f181c = (ww5) f17372i.m1531G(ta6Var.m10003t());
        } else if (!ta6Var.m10003t().equals(ka6.COMPRESSED)) {
            nl5.m7797e("For CURVE25519 EcPointFormat must be compressed");
            return null;
        }
        return c0017abM11426b.m296k();
    }

    /* JADX INFO: renamed from: d */
    public static cb6 m10538d(dx5 dx5Var) {
        xw5 xw5Var = dx5Var.f3951j;
        if (xw5Var.f19251a.equals(vw5.f17927e)) {
            bb6 bb6VarM1909B = cb6.m1909B();
            bb6VarM1909B.m6826e();
            ((cb6) bb6VarM1909B.f9243b).zzf = 0;
            ta6 ta6VarM10539e = m10539e(xw5Var);
            bb6VarM1909B.m6826e();
            cb6.m1915y((cb6) bb6VarM1909B.f9243b, ta6VarM10539e);
            byte[] bArrM3329b = dx5Var.f3953l.m3329b();
            ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
            bb6VarM1909B.m6826e();
            cb6.m1914x((cb6) bb6VarM1909B.f9243b, ah5VarM11293e);
            ah5 ah5Var = xg5.f18961b;
            bb6VarM1909B.m6826e();
            cb6.m1908A((cb6) bb6VarM1909B.f9243b, ah5Var);
            return (cb6) bb6VarM1909B.m6825d();
        }
        int iM10535a = m10535a(xw5Var.f19251a);
        ECPoint eCPoint = dx5Var.f3952k;
        if (eCPoint == null) {
            nl5.m7797e("NistCurvePoint was null for NIST curve");
            return null;
        }
        bb6 bb6VarM1909B2 = cb6.m1909B();
        bb6VarM1909B2.m6826e();
        ((cb6) bb6VarM1909B2.f9243b).zzf = 0;
        ta6 ta6VarM10539e2 = m10539e(xw5Var);
        bb6VarM1909B2.m6826e();
        cb6.m1915y((cb6) bb6VarM1909B2.f9243b, ta6VarM10539e2);
        byte[] bArrM2962A0 = dc0.m2962A0(eCPoint.getAffineX(), iM10535a);
        ah5 ah5VarM11293e2 = xg5.m11293e(bArrM2962A0, 0, bArrM2962A0.length);
        bb6VarM1909B2.m6826e();
        cb6.m1914x((cb6) bb6VarM1909B2.f9243b, ah5VarM11293e2);
        byte[] bArrM2962A1 = dc0.m2962A0(eCPoint.getAffineY(), iM10535a);
        ah5 ah5VarM11293e3 = xg5.m11293e(bArrM2962A1, 0, bArrM2962A1.length);
        bb6VarM1909B2.m6826e();
        cb6.m1908A((cb6) bb6VarM1909B2.f9243b, ah5VarM11293e3);
        return (cb6) bb6VarM1909B2.m6825d();
    }

    /* JADX INFO: renamed from: e */
    public static ta6 m10539e(xw5 xw5Var) {
        eb6 eb6VarM4118t = gb6.m4118t();
        mb6 mb6Var = (mb6) f17371h.m1530F(xw5Var.f19251a);
        eb6VarM4118t.m6826e();
        ((gb6) eb6VarM4118t.f9243b).zze = mb6Var.zza();
        wb6 wb6Var = (wb6) f17370g.m1530F(xw5Var.f19252b);
        eb6VarM4118t.m6826e();
        ((gb6) eb6VarM4118t.f9243b).zzf = wb6Var.zza();
        e75 e75Var = xw5Var.f19256f;
        if (e75Var != null && e75Var.f4142a.length > 0) {
            byte[] bArrM3329b = e75Var.m3329b();
            ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
            eb6VarM4118t.m6826e();
            gb6.m4119u((gb6) eb6VarM4118t.f9243b, ah5VarM11293e);
        }
        gb6 gb6Var = (gb6) eb6VarM4118t.m6825d();
        try {
            od6 od6VarM8038v = od6.m8038v(jd1.m6442n0(xw5Var.f19255e), hh5.f6619a);
            ha6 ha6VarM4888t = ia6.m4888t();
            md6 md6VarM8036t = od6.m8036t();
            md6VarM8036t.m7469g(od6VarM8038v.m8045C());
            md6VarM8036t.m7471i(2);
            md6VarM8036t.m7470h(od6VarM8038v.m8044B());
            od6 od6Var = (od6) md6VarM8036t.m6825d();
            ha6VarM4888t.m6826e();
            ia6.m4889u((ia6) ha6VarM4888t.f9243b, od6Var);
            ia6 ia6Var = (ia6) ha6VarM4888t.m6825d();
            ww5 ww5Var = xw5Var.f19253c;
            if (ww5Var == null) {
                ww5Var = ww5.f18580b;
            }
            ra6 ra6VarM10000y = ta6.m10000y();
            ra6VarM10000y.m6826e();
            ta6.m9999w((ta6) ra6VarM10000y.f9243b, gb6Var);
            ra6VarM10000y.m6826e();
            ta6.m9997u((ta6) ra6VarM10000y.f9243b, ia6Var);
            ka6 ka6Var = (ka6) f17372i.m1530F(ww5Var);
            ra6VarM10000y.m6826e();
            ((ta6) ra6VarM10000y.f9243b).zzh = ka6Var.zza();
            return (ta6) ra6VarM10000y.m6825d();
        } catch (th5 e) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
        }
    }
}
