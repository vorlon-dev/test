package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s16 {

    /* JADX INFO: renamed from: a */
    public static final ECParameterSpec f15128a = m9718b("115792089210356248762697446949407573530086143415290314195533631308867097853951", "115792089210356248762697446949407573529996955224135760342422259061068512044369", "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b", "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5");

    /* JADX INFO: renamed from: b */
    public static final ECParameterSpec f15129b = m9718b("39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319", "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643", "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef", "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f");

    /* JADX INFO: renamed from: c */
    public static final ECParameterSpec f15130c = m9718b("6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151", "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449", "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00", "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650");

    /* JADX INFO: renamed from: d */
    public static final BigInteger f15131d = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: e */
    public static final BigInteger f15132e = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: f */
    public static final BigInteger f15133f = BigInteger.valueOf(4);

    /* JADX INFO: renamed from: g */
    public static final BigInteger f15134g = BigInteger.valueOf(8);

    /* JADX INFO: renamed from: a */
    public static BigInteger m9717a(EllipticCurve ellipticCurve) {
        ECField field = ellipticCurve.getField();
        if (field instanceof ECFieldFp) {
            return ((ECFieldFp) field).getP();
        }
        nl5.m7797e("Only curves over prime order fields are supported");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ECParameterSpec m9718b(String str, String str2, String str3, String str4, String str5) {
        BigInteger bigInteger = new BigInteger(str);
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(bigInteger), bigInteger.subtract(new BigInteger("3")), new BigInteger(str3, 16)), new ECPoint(new BigInteger(str4, 16), new BigInteger(str5, 16)), new BigInteger(str2), 1);
    }

    /* JADX INFO: renamed from: c */
    public static ECPoint m9719c(BigInteger bigInteger, ECParameterSpec eCParameterSpec) throws GeneralSecurityException {
        ECPoint eCPoint;
        if (!m9724h(eCParameterSpec, f15128a) && !m9724h(eCParameterSpec, f15129b) && !m9724h(eCParameterSpec, f15130c)) {
            nl5.m7797e("spec must be NIST P256, P384 or P521");
            return null;
        }
        if (bigInteger.signum() != 1) {
            nl5.m7797e("k must be positive");
            return null;
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            nl5.m7797e("k must be smaller than the order of the generator");
            return null;
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        m9723g(generator, curve);
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger bigIntegerM9717a = m9717a(curve);
        v16 v16VarM9720d = m9720d(ECPoint.POINT_INFINITY, bigIntegerM9717a);
        v16 v16VarM9720d2 = m9720d(generator, bigIntegerM9717a);
        for (int iBitLength = bigInteger.bitLength(); iBitLength >= 0; iBitLength--) {
            if (bigInteger.testBit(iBitLength)) {
                v16VarM9720d = m9722f(v16VarM9720d, v16VarM9720d2, a, bigIntegerM9717a);
                v16VarM9720d2 = m9721e(v16VarM9720d2, a, bigIntegerM9717a);
            } else {
                v16VarM9720d2 = m9722f(v16VarM9720d, v16VarM9720d2, a, bigIntegerM9717a);
                v16VarM9720d = m9721e(v16VarM9720d, a, bigIntegerM9717a);
            }
        }
        if (v16VarM9720d.f17420c.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger bigIntegerModInverse = v16VarM9720d.f17420c.modInverse(bigIntegerM9717a);
            BigInteger bigIntegerMod = bigIntegerModInverse.multiply(bigIntegerModInverse).mod(bigIntegerM9717a);
            eCPoint = new ECPoint(v16VarM9720d.f17418a.multiply(bigIntegerMod).mod(bigIntegerM9717a), v16VarM9720d.f17419b.multiply(bigIntegerMod).mod(bigIntegerM9717a).multiply(bigIntegerModInverse).mod(bigIntegerM9717a));
        }
        m9723g(eCPoint, curve);
        return eCPoint;
    }

    /* JADX INFO: renamed from: d */
    public static v16 m9720d(ECPoint eCPoint, BigInteger bigInteger) {
        if (eCPoint.equals(ECPoint.POINT_INFINITY)) {
            return v16.f17417d;
        }
        BigInteger bigIntegerMod = new BigInteger(1, g56.m4056a((bigInteger.bitLength() + 8) / 8)).mod(bigInteger);
        BigInteger bigIntegerMod2 = bigIntegerMod.multiply(bigIntegerMod).mod(bigInteger);
        return new v16(eCPoint.getAffineX().multiply(bigIntegerMod2).mod(bigInteger), eCPoint.getAffineY().multiply(bigIntegerMod2.multiply(bigIntegerMod).mod(bigInteger)).mod(bigInteger), bigIntegerMod);
    }

    /* JADX INFO: renamed from: e */
    public static v16 m9721e(v16 v16Var, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = v16Var.f17419b;
        BigInteger bigInteger4 = v16Var.f17420c;
        BigInteger bigInteger5 = v16Var.f17419b;
        BigInteger bigInteger6 = v16Var.f17418a;
        if (bigInteger3.equals(BigInteger.ZERO)) {
            return v16.f17417d;
        }
        BigInteger bigIntegerMod = bigInteger6.multiply(bigInteger6).mod(bigInteger2);
        BigInteger bigIntegerMod2 = bigInteger5.multiply(bigInteger5).mod(bigInteger2);
        BigInteger bigIntegerMod3 = bigIntegerMod2.multiply(bigIntegerMod2).mod(bigInteger2);
        BigInteger bigIntegerMod4 = bigInteger4.multiply(bigInteger4).mod(bigInteger2);
        BigInteger bigIntegerAdd = bigInteger6.add(bigIntegerMod2);
        BigInteger bigIntegerSubtract = bigIntegerAdd.multiply(bigIntegerAdd).mod(bigInteger2).subtract(bigIntegerMod).subtract(bigIntegerMod3);
        BigInteger bigInteger7 = f15131d;
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigInteger7);
        BigInteger bigIntegerAdd2 = bigIntegerMod.multiply(f15132e).add(bigInteger.multiply(bigIntegerMod4).multiply(bigIntegerMod4).mod(bigInteger2));
        BigInteger bigIntegerMod5 = bigIntegerAdd2.multiply(bigIntegerAdd2).mod(bigInteger2).subtract(bigIntegerMultiply.multiply(bigInteger7)).mod(bigInteger2);
        BigInteger bigIntegerMod6 = bigIntegerAdd2.multiply(bigIntegerMultiply.subtract(bigIntegerMod5)).mod(bigInteger2).subtract(bigIntegerMod3.multiply(f15134g)).mod(bigInteger2);
        BigInteger bigIntegerAdd3 = bigInteger5.add(bigInteger4);
        return new v16(bigIntegerMod5, bigIntegerMod6, bigIntegerAdd3.multiply(bigIntegerAdd3).mod(bigInteger2).subtract(bigIntegerMod2).subtract(bigIntegerMod4).mod(bigInteger2));
    }

    /* JADX INFO: renamed from: f */
    public static v16 m9722f(v16 v16Var, v16 v16Var2, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = v16Var.f17420c;
        BigInteger bigInteger4 = BigInteger.ZERO;
        boolean zEquals = bigInteger3.equals(bigInteger4);
        BigInteger bigInteger5 = v16Var.f17420c;
        if (zEquals) {
            return v16Var2;
        }
        boolean zEquals2 = v16Var2.f17420c.equals(bigInteger4);
        BigInteger bigInteger6 = v16Var2.f17420c;
        if (zEquals2) {
            return v16Var;
        }
        BigInteger bigIntegerMod = bigInteger5.multiply(bigInteger5).mod(bigInteger2);
        BigInteger bigIntegerMod2 = bigInteger6.multiply(bigInteger6).mod(bigInteger2);
        BigInteger bigIntegerMod3 = v16Var.f17418a.multiply(bigIntegerMod2).mod(bigInteger2);
        BigInteger bigIntegerMod4 = v16Var2.f17418a.multiply(bigIntegerMod).mod(bigInteger2);
        BigInteger bigIntegerMod5 = v16Var.f17419b.multiply(bigInteger6).mod(bigInteger2).multiply(bigIntegerMod2).mod(bigInteger2);
        BigInteger bigIntegerMod6 = v16Var2.f17419b.multiply(bigInteger5).mod(bigInteger2).multiply(bigIntegerMod).mod(bigInteger2);
        if (bigIntegerMod3.equals(bigIntegerMod4)) {
            return !bigIntegerMod5.equals(bigIntegerMod6) ? v16.f17417d : m9721e(v16Var, bigInteger, bigInteger2);
        }
        BigInteger bigIntegerMod7 = bigIntegerMod4.subtract(bigIntegerMod3).mod(bigInteger2);
        BigInteger bigIntegerMod8 = bigIntegerMod7.multiply(f15133f).multiply(bigIntegerMod7).mod(bigInteger2);
        BigInteger bigIntegerMod9 = bigIntegerMod7.multiply(bigIntegerMod8).mod(bigInteger2);
        BigInteger bigIntegerSubtract = bigIntegerMod6.subtract(bigIntegerMod5);
        BigInteger bigInteger7 = f15131d;
        BigInteger bigIntegerMod10 = bigIntegerSubtract.multiply(bigInteger7).mod(bigInteger2);
        BigInteger bigIntegerMod11 = bigIntegerMod3.multiply(bigIntegerMod8).mod(bigInteger2);
        BigInteger bigIntegerMod12 = bigIntegerMod10.multiply(bigIntegerMod10).mod(bigInteger2).subtract(bigIntegerMod9).subtract(bigIntegerMod11.multiply(bigInteger7)).mod(bigInteger2);
        BigInteger bigIntegerMod13 = bigIntegerMod10.multiply(bigIntegerMod11.subtract(bigIntegerMod12)).subtract(bigIntegerMod5.multiply(bigInteger7).multiply(bigIntegerMod9)).mod(bigInteger2);
        BigInteger bigIntegerAdd = bigInteger5.add(bigInteger6);
        return new v16(bigIntegerMod12, bigIntegerMod13, bigIntegerAdd.multiply(bigIntegerAdd).mod(bigInteger2).subtract(bigIntegerMod).subtract(bigIntegerMod2).multiply(bigIntegerMod7).mod(bigInteger2));
    }

    /* JADX INFO: renamed from: g */
    public static void m9723g(ECPoint eCPoint, EllipticCurve ellipticCurve) {
        BigInteger bigIntegerM9717a = m9717a(ellipticCurve);
        BigInteger affineX = eCPoint.getAffineX();
        BigInteger affineY = eCPoint.getAffineY();
        if (affineX == null || affineY == null) {
            nl5.m7797e("point is at infinity");
            return;
        }
        if (affineX.signum() == -1 || affineX.compareTo(bigIntegerM9717a) >= 0) {
            nl5.m7797e("x is out of range");
            return;
        }
        if (affineY.signum() == -1 || affineY.compareTo(bigIntegerM9717a) >= 0) {
            nl5.m7797e("y is out of range");
        } else {
            if (affineY.multiply(affineY).mod(bigIntegerM9717a).equals(affineX.multiply(affineX).add(ellipticCurve.getA()).multiply(affineX).add(ellipticCurve.getB()).mod(bigIntegerM9717a))) {
                return;
            }
            nl5.m7797e("Point is not on curve");
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m9724h(ECParameterSpec eCParameterSpec, ECParameterSpec eCParameterSpec2) {
        return eCParameterSpec.getCurve().equals(eCParameterSpec2.getCurve()) && eCParameterSpec.getGenerator().equals(eCParameterSpec2.getGenerator()) && eCParameterSpec.getOrder().equals(eCParameterSpec2.getOrder()) && eCParameterSpec.getCofactor() == eCParameterSpec2.getCofactor();
    }
}
