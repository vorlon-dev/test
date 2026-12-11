package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qg6 implements fl5 {

    /* JADX INFO: renamed from: a */
    public static final bm0 f14148a;

    /* JADX INFO: renamed from: b */
    public static final bm0 f14149b;

    static {
        kx4 kx4VarM1528E = bm0.m1528E();
        kx4VarM1528E.m6983D(vg6.f17676a, vw5.f17924b);
        kx4VarM1528E.m6983D(vg6.f17677b, vw5.f17925c);
        kx4VarM1528E.m6983D(vg6.f17678c, vw5.f17926d);
        f14148a = kx4VarM1528E.m7002x();
        kx4 kx4VarM1528E2 = bm0.m1528E();
        kx4VarM1528E2.m6983D(ug6.f17012a, ww5.f18581c);
        kx4VarM1528E2.m6983D(ug6.f17013b, ww5.f18580b);
        kx4VarM1528E2.m6983D(ug6.f17014c, ww5.f18582d);
        f14149b = kx4VarM1528E2.m7002x();
    }

    /* JADX INFO: renamed from: a */
    public static final String m9214a(uw5 uw5Var) throws GeneralSecurityException {
        if (uw5Var.equals(uw5.f17321b)) {
            return "HmacSha1";
        }
        if (uw5Var == uw5.f17322c) {
            return "HmacSha224";
        }
        if (uw5Var == uw5.f17323d) {
            return "HmacSha256";
        }
        if (uw5Var == uw5.f17324e) {
            return "HmacSha384";
        }
        if (uw5Var == uw5.f17325f) {
            return "HmacSha512";
        }
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: ".concat(String.valueOf(uw5Var)));
    }

    /* JADX INFO: renamed from: b */
    public static qg6 m9215b(dx5 dx5Var) throws GeneralSecurityException {
        xw5 xw5Var = dx5Var.f3951j;
        vg6 vg6Var = (vg6) f14148a.m1530F(xw5Var.f19251a);
        ECPoint eCPoint = dx5Var.f3952k;
        byte[] byteArray = eCPoint.getAffineX().toByteArray();
        byte[] byteArray2 = eCPoint.getAffineY().toByteArray();
        ECParameterSpec eCParameterSpecM8851X = pd6.m8851X(vg6Var);
        ECPoint eCPoint2 = new ECPoint(new BigInteger(1, byteArray), new BigInteger(1, byteArray2));
        s16.m9723g(eCPoint2, eCParameterSpecM8851X.getCurve());
        ECPublicKey eCPublicKey = (ECPublicKey) ((KeyFactory) wg6.f18314f.f18315a.zza("EC")).generatePublic(new ECPublicKeySpec(eCPoint2, eCParameterSpecM8851X));
        e75 e75Var = xw5Var.f19256f;
        if (e75Var != null) {
            e75Var.m3329b();
        }
        m9214a(xw5Var.f19252b);
        q65.m9065E(xw5Var);
        dx5Var.f3954m.m3329b();
        qg6 qg6Var = new qg6();
        s16.m9723g(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        return qg6Var;
    }
}
