package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.onesignal.common.AndroidUtils;
import io.flutter.plugins.firebase.auth.Constants;
import io.ktor.util.date.GMTDateParser;
import java.io.File;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import javax.crypto.KeyAgreement;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pd6 {

    /* JADX INFO: renamed from: c */
    public static final po5 f13366c;

    /* JADX INFO: renamed from: d */
    public static final po5 f13367d;

    /* JADX INFO: renamed from: g */
    public static final k46 f13370g;

    /* JADX INFO: renamed from: h */
    public static final g46 f13371h;

    /* JADX INFO: renamed from: i */
    public static final u26 f13372i;

    /* JADX INFO: renamed from: j */
    public static final n26 f13373j;

    /* JADX INFO: renamed from: a */
    public static final char[] f13364a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b */
    public static final char[] f13365b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};

    /* JADX INFO: renamed from: e */
    public static final no5 f13368e = new no5(7);

    /* JADX INFO: renamed from: f */
    public static final v46 f13369f = new v46(fr5.class, yk5.class, new dp5(13));

    static {
        int i = 5;
        f13366c = new po5("NONE", i);
        f13367d = new po5("PENDING", i);
        int i2 = 3;
        f13370g = new k46(w56.class, new t06(i2));
        int i3 = 4;
        f13371h = new g46("type.googleapis.com/google.crypto.tink.AesCmacKey", new p06(i3));
        f13372i = new u26(k56.class, new q26(i2));
        f13373j = new n26("type.googleapis.com/google.crypto.tink.AesCmacKey", new s06(i3));
    }

    /* JADX INFO: renamed from: A */
    public static boolean m8834A() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX INFO: renamed from: B */
    public static final C0455b1 m8835B(Object[] objArr) {
        objArr.getClass();
        return new C0455b1(objArr);
    }

    /* JADX INFO: renamed from: C */
    public static TypedArray m8836C(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX INFO: renamed from: F */
    public static boolean m8837F(Parcel parcel, int i) {
        m8861d0(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: G */
    public static Boolean m8838G(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        if (iM8844M == 0) {
            return null;
        }
        m8867g0(parcel, iM8844M, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* JADX INFO: renamed from: H */
    public static IBinder m8839H(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM8844M);
        return strongBinder;
    }

    /* JADX INFO: renamed from: I */
    public static int m8840I(Parcel parcel, int i) {
        m8861d0(parcel, i, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: J */
    public static Integer m8841J(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        if (iM8844M == 0) {
            return null;
        }
        m8867g0(parcel, iM8844M, 4);
        return Integer.valueOf(parcel.readInt());
    }

    /* JADX INFO: renamed from: K */
    public static long m8842K(Parcel parcel, int i) {
        m8861d0(parcel, i, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: L */
    public static Long m8843L(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        if (iM8844M == 0) {
            return null;
        }
        m8867g0(parcel, iM8844M, 8);
        return Long.valueOf(parcel.readLong());
    }

    /* JADX INFO: renamed from: M */
    public static int m8844M(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: R */
    public static void m8845R(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m8844M(parcel, i));
    }

    /* JADX INFO: renamed from: S */
    public static int m8846S(Parcel parcel) {
        int i = parcel.readInt();
        int iM8844M = m8844M(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new ts3("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iM8844M + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new ts3(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: T */
    public static int m8847T(EllipticCurve ellipticCurve) {
        return (s16.m9717a(ellipticCurve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
    }

    /* JADX INFO: renamed from: U */
    public static String m8848U(String str) throws z85 {
        if (str.isEmpty()) {
            return null;
        }
        try {
            ll5 ll5Var = new ll5();
            ll5Var.zza(str);
            if (TextUtils.isEmpty(ll5Var.f10065b)) {
                throw new z85("No error message: ".concat(str));
            }
            return ll5Var.f10065b;
        } catch (Exception e) {
            throw new z85(n32.m7632h("Json conversion failed! ", e.getMessage()), e);
        }
    }

    /* JADX INFO: renamed from: V */
    public static BigInteger m8849V(BigInteger bigInteger, boolean z, EllipticCurve ellipticCurve) throws GeneralSecurityException {
        BigInteger bigIntegerM9717a = s16.m9717a(ellipticCurve);
        BigInteger bigIntegerMod = bigInteger.multiply(bigInteger).add(ellipticCurve.getA()).multiply(bigInteger).add(ellipticCurve.getB()).mod(bigIntegerM9717a);
        if (bigIntegerM9717a.signum() != 1) {
            throw new InvalidAlgorithmParameterException("p must be positive");
        }
        BigInteger bigIntegerMod2 = bigIntegerMod.mod(bigIntegerM9717a);
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        if (!bigIntegerMod2.equals(bigIntegerAdd)) {
            if (bigIntegerM9717a.testBit(0) && bigIntegerM9717a.testBit(1)) {
                bigIntegerAdd = bigIntegerMod2.modPow(bigIntegerM9717a.add(BigInteger.ONE).shiftRight(2), bigIntegerM9717a);
            } else if (!bigIntegerM9717a.testBit(0) || bigIntegerM9717a.testBit(1)) {
                bigIntegerAdd = null;
            } else {
                bigIntegerAdd = BigInteger.ONE;
                BigInteger bigIntegerShiftRight = bigIntegerM9717a.subtract(bigIntegerAdd).shiftRight(1);
                int i = 0;
                while (true) {
                    BigInteger bigIntegerMod3 = bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigIntegerMod2).mod(bigIntegerM9717a);
                    if (!bigIntegerMod3.equals(BigInteger.ZERO)) {
                        BigInteger bigIntegerModPow = bigIntegerMod3.modPow(bigIntegerShiftRight, bigIntegerM9717a);
                        BigInteger bigIntegerMod4 = BigInteger.ONE;
                        if (bigIntegerModPow.add(bigIntegerMod4).equals(bigIntegerM9717a)) {
                            BigInteger bigIntegerShiftRight2 = bigIntegerM9717a.add(bigIntegerMod4).shiftRight(1);
                            BigInteger bigIntegerMod5 = bigIntegerAdd;
                            for (int iBitLength = bigIntegerShiftRight2.bitLength() - 2; iBitLength >= 0; iBitLength--) {
                                BigInteger bigIntegerMultiply = bigIntegerMod5.multiply(bigIntegerMod4);
                                bigIntegerMod5 = bigIntegerMod5.multiply(bigIntegerMod5).add(bigIntegerMod4.multiply(bigIntegerMod4).mod(bigIntegerM9717a).multiply(bigIntegerMod3)).mod(bigIntegerM9717a);
                                BigInteger bigIntegerMod6 = bigIntegerMultiply.add(bigIntegerMultiply).mod(bigIntegerM9717a);
                                if (bigIntegerShiftRight2.testBit(iBitLength)) {
                                    BigInteger bigIntegerMod7 = bigIntegerMod5.multiply(bigIntegerAdd).add(bigIntegerMod6.multiply(bigIntegerMod3)).mod(bigIntegerM9717a);
                                    bigIntegerMod4 = bigIntegerAdd.multiply(bigIntegerMod6).add(bigIntegerMod5).mod(bigIntegerM9717a);
                                    bigIntegerMod5 = bigIntegerMod7;
                                } else {
                                    bigIntegerMod4 = bigIntegerMod6;
                                }
                            }
                            bigIntegerAdd = bigIntegerMod5;
                        } else {
                            if (!bigIntegerModPow.equals(bigIntegerMod4)) {
                                throw new InvalidAlgorithmParameterException("p is not prime");
                            }
                            bigIntegerAdd = bigIntegerAdd.add(bigIntegerMod4);
                            i++;
                            if (i == 128 && !bigIntegerM9717a.isProbablePrime(80)) {
                                throw new InvalidAlgorithmParameterException("p is not prime");
                            }
                        }
                    }
                }
            }
            if (bigIntegerAdd != null && bigIntegerAdd.multiply(bigIntegerAdd).mod(bigIntegerM9717a).compareTo(bigIntegerMod2) != 0) {
                nl5.m7797e("Could not find a modular square root");
                return null;
            }
        }
        return z != bigIntegerAdd.testBit(0) ? bigIntegerM9717a.subtract(bigIntegerAdd).mod(bigIntegerM9717a) : bigIntegerAdd;
    }

    /* JADX INFO: renamed from: W */
    public static KeyPair m8850W(ECParameterSpec eCParameterSpec) throws InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) wg6.f18313e.f18315a.zza("EC");
        keyPairGenerator.initialize(eCParameterSpec);
        return keyPairGenerator.generateKeyPair();
    }

    /* JADX INFO: renamed from: X */
    public static ECParameterSpec m8851X(vg6 vg6Var) throws NoSuchAlgorithmException {
        int iOrdinal = vg6Var.ordinal();
        if (iOrdinal == 0) {
            return s16.f15128a;
        }
        if (iOrdinal == 1) {
            return s16.f15129b;
        }
        if (iOrdinal == 2) {
            return s16.f15130c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(String.valueOf(vg6Var)));
    }

    /* JADX INFO: renamed from: Y */
    public static ECPoint m8852Y(EllipticCurve ellipticCurve, ug6 ug6Var, byte[] bArr) throws GeneralSecurityException {
        int iM8847T = m8847T(ellipticCurve);
        int iOrdinal = ug6Var.ordinal();
        boolean z = false;
        if (iOrdinal == 0) {
            if (bArr.length != (iM8847T * 2) + 1) {
                nl5.m7797e("invalid point size");
                return null;
            }
            if (bArr[0] != 4) {
                nl5.m7797e("invalid point format");
                return null;
            }
            int i = iM8847T + 1;
            ECPoint eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, i)), new BigInteger(1, Arrays.copyOfRange(bArr, i, bArr.length)));
            s16.m9723g(eCPoint, ellipticCurve);
            return eCPoint;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new GeneralSecurityException("invalid format:".concat(String.valueOf(ug6Var)));
            }
            if (bArr.length != iM8847T * 2) {
                nl5.m7797e("invalid point size");
                return null;
            }
            ECPoint eCPoint2 = new ECPoint(new BigInteger(1, Arrays.copyOf(bArr, iM8847T)), new BigInteger(1, Arrays.copyOfRange(bArr, iM8847T, bArr.length)));
            s16.m9723g(eCPoint2, ellipticCurve);
            return eCPoint2;
        }
        BigInteger bigIntegerM9717a = s16.m9717a(ellipticCurve);
        if (bArr.length != iM8847T + 1) {
            nl5.m7797e("compressed point has wrong length");
            return null;
        }
        byte b = bArr[0];
        if (b != 2) {
            if (b != 3) {
                nl5.m7797e("invalid format");
                return null;
            }
            z = true;
        }
        BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(bArr, 1, bArr.length));
        if (bigInteger.signum() != -1 && bigInteger.compareTo(bigIntegerM9717a) < 0) {
            return new ECPoint(bigInteger, m8849V(bigInteger, z, ellipticCurve));
        }
        nl5.m7797e("x is out of range");
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static pb5 m8853Z(String str, pb5 pb5Var) throws z85 {
        if (pb5Var == null) {
            return null;
        }
        try {
            return pb5Var.zza(str);
        } catch (Exception e) {
            throw new z85(n32.m7632h("Json conversion failed! ", e.getMessage()), e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C2972ws m8854a(int i, EnumC2805ss enumC2805ss, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        EnumC2805ss enumC2805ss2 = EnumC2805ss.f15665a;
        if (i3 != 0) {
            enumC2805ss = enumC2805ss2;
        }
        if (i == -2) {
            if (enumC2805ss != enumC2805ss2) {
                return new k60(1, enumC2805ss);
            }
            InterfaceC2437kw.f9494h.getClass();
            return new C2972ws(C2388jw.f8745b);
        }
        if (i == -1) {
            if (enumC2805ss == enumC2805ss2) {
                return new k60(1, EnumC2805ss.f15666b);
            }
            C0522cg.m1952l("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return enumC2805ss == enumC2805ss2 ? new C2972ws(0) : new k60(1, enumC2805ss);
        }
        if (i != Integer.MAX_VALUE) {
            return enumC2805ss == enumC2805ss2 ? new C2972ws(i) : new k60(i, enumC2805ss);
        }
        return new C2972ws(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a0 */
    public static lg5 m8855a0(AbstractC2744rg abstractC2744rg, String str) {
        lh0.m7228k(abstractC2744rg);
        if (abstractC2744rg instanceof ie1) {
            ie1 ie1Var = (ie1) abstractC2744rg;
            return new lg5(ie1Var.f7156a, ie1Var.f7157b, Constants.SIGN_IN_METHOD_GOOGLE, null, null, str, null, null);
        }
        if (abstractC2744rg instanceof dw0) {
            return new lg5(null, ((dw0) abstractC2744rg).f3931a, Constants.SIGN_IN_METHOD_FACEBOOK, null, null, str, null, null);
        }
        if (abstractC2744rg instanceof zl4) {
            zl4 zl4Var = (zl4) abstractC2744rg;
            return new lg5(null, zl4Var.f20618a, Constants.SIGN_IN_METHOD_TWITTER, zl4Var.f20619b, null, str, null, null);
        }
        if (abstractC2744rg instanceof id1) {
            return new lg5(null, ((id1) abstractC2744rg).f7143a, Constants.SIGN_IN_METHOD_GITHUB, null, null, str, null, null);
        }
        if (abstractC2744rg instanceof bc3) {
            return new lg5(null, null, Constants.SIGN_IN_METHOD_PLAY_GAMES, null, ((bc3) abstractC2744rg).f1441a, str, null, null);
        }
        if (!(abstractC2744rg instanceof wl5)) {
            C0522cg.m1952l("Unsupported credential type.");
            return null;
        }
        wl5 wl5Var = (wl5) abstractC2744rg;
        lg5 lg5Var = wl5Var.f18449d;
        return lg5Var != null ? lg5Var : new lg5(wl5Var.f18447b, wl5Var.f18448c, wl5Var.f18446a, wl5Var.f18451f, null, str, wl5Var.f18450e, wl5Var.f18452v);
    }

    /* JADX INFO: renamed from: b */
    public static final e64 m8856b(Object obj) {
        if (obj == null) {
            obj = yk3.f19809c;
        }
        return new e64(obj);
    }

    /* JADX INFO: renamed from: b0 */
    public static xm5 m8857b0(qo5 qo5Var) throws GeneralSecurityException {
        if (qo5Var.equals(qo5.f14286E)) {
            return xm5.f19065c;
        }
        if (qo5Var == qo5.f14287F) {
            return xm5.f19068f;
        }
        if (qo5Var == qo5.f14289H) {
            return xm5.f19067e;
        }
        if (qo5Var == qo5.f14288G) {
            return xm5.f19066d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(qo5Var)));
    }

    /* JADX INFO: renamed from: c */
    public static Object m8858c(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public static qo5 m8859c0(xm5 xm5Var) throws GeneralSecurityException {
        if (xm5Var == xm5.f19065c) {
            return qo5.f14286E;
        }
        if (xm5Var == xm5.f19068f) {
            return qo5.f14287F;
        }
        if (xm5Var == xm5.f19066d) {
            return qo5.f14288G;
        }
        if (xm5Var == xm5.f19067e) {
            return qo5.f14289H;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
    }

    /* JADX INFO: renamed from: d */
    public static void m8860d(Parcel parcel, Parcelable parcelable, int i) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static void m8861d0(Parcel parcel, int i, int i2) {
        int iM8844M = m8844M(parcel, i);
        if (iM8844M == i2) {
            return;
        }
        String hexString = Integer.toHexString(iM8844M);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iM8844M).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iM8844M);
        throw new ts3(n32.m7636l(sb, " (0x", hexString, ")"), parcel);
    }

    /* JADX INFO: renamed from: e */
    public static final void m8862e(tr0 tr0Var) {
        tr0Var.getClass();
        if ((tr0Var instanceof y64 ? (y64) tr0Var : null) != null) {
            return;
        }
        a73.m196g(fm3.m3701a(tr0Var.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: SQLiteException -> 0x00b7, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[Catch: SQLiteException -> 0x00b7, LOOP:0: B:29:0x0080->B:32:0x008a, LOOP_END, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc A[Catch: SQLiteException -> 0x00b7, LOOP:1: B:38:0x00bc->B:43:0x00ce, LOOP_START, PHI: r1
  0x00bc: PHI (r1v5 int) = (r1v4 int), (r1v6 int) binds: [B:37:0x00ba, B:43:0x00ce] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[Catch: SQLiteException -> 0x00b7, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7 A[Catch: SQLiteException -> 0x00b7, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7 A[Catch: SQLiteException -> 0x00b7, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: e0 */
    public static void m8863e0(cs5 cs5Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        SQLiteDatabase sQLiteDatabase2;
        Throwable th;
        Cursor cursorQuery;
        HashSet hashSet;
        Cursor cursorRawQuery;
        int i;
        int i2;
        if (cs5Var == null) {
            C0522cg.m1952l("Monitor must not be null");
            return;
        }
        Cursor cursor = null;
        try {
            try {
                try {
                    try {
                        sQLiteDatabase2 = sQLiteDatabase;
                        try {
                            cursorQuery = sQLiteDatabase2.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                            try {
                                try {
                                    boolean zMoveToFirst = cursorQuery.moveToFirst();
                                    cursorQuery.close();
                                    if (!zMoveToFirst) {
                                        sQLiteDatabase2.execSQL(str2);
                                    }
                                } catch (SQLiteException e) {
                                    e = e;
                                    cs5Var.f3251x.m12037c(str, e, "Error querying for table");
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            cursorQuery = null;
                            cs5Var.f3251x.m12037c(str, e, "Error querying for table");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            sQLiteDatabase2.execSQL(str2);
                            hashSet = new HashSet();
                            StringBuilder sb = new StringBuilder(str.length() + 22);
                            sb.append("SELECT * FROM ");
                            sb.append(str);
                            sb.append(" LIMIT 0");
                            cursorRawQuery = sQLiteDatabase2.rawQuery(sb.toString(), null);
                            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                            cursorRawQuery.close();
                            for (String str4 : str3.split(",")) {
                                if (hashSet.remove(str4)) {
                                    StringBuilder sb2 = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                                    sb2.append("Table ");
                                    sb2.append(str);
                                    sb2.append(" is missing required column: ");
                                    sb2.append(str4);
                                    throw new SQLiteException(sb2.toString());
                                }
                            }
                            if (strArr != null) {
                                for (i = 0; i < strArr.length; i += 2) {
                                    if (!hashSet.remove(strArr[i])) {
                                        sQLiteDatabase2.execSQL(strArr[i + 1]);
                                    }
                                }
                            }
                            if (hashSet.isEmpty()) {
                                return;
                            }
                            cs5Var.f3251x.m12037c(str, TextUtils.join(", ", hashSet), "Table has extra columns. table, columns");
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (cursor != null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    sQLiteDatabase2 = sQLiteDatabase;
                }
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                while (i2 < r0) {
                    if (hashSet.remove(str4)) {
                        StringBuilder sb3 = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                        sb3.append("Table ");
                        sb3.append(str);
                        sb3.append(" is missing required column: ");
                        sb3.append(str4);
                        throw new SQLiteException(sb3.toString());
                    }
                }
                if (strArr != null) {
                    while (i < strArr.length) {
                        if (!hashSet.remove(strArr[i])) {
                            sQLiteDatabase2.execSQL(strArr[i + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    cs5Var.f3251x.m12037c(str, TextUtils.join(", ", hashSet), "Table has extra columns. table, columns");
                    return;
                }
                return;
            } catch (Throwable th4) {
                cursorRawQuery.close();
                throw th4;
            }
            hashSet = new HashSet();
            StringBuilder sb4 = new StringBuilder(str.length() + 22);
            sb4.append("SELECT * FROM ");
            sb4.append(str);
            sb4.append(" LIMIT 0");
            cursorRawQuery = sQLiteDatabase2.rawQuery(sb4.toString(), null);
        } catch (SQLiteException e4) {
            cs5Var.f3248f.m12036b(str, "Failed to verify columns on table that was just created");
            throw e4;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final p22 m8864f(nh0 nh0Var) {
        nh0Var.getClass();
        p22 p22Var = nh0Var instanceof p22 ? (p22) nh0Var : null;
        if (p22Var != null) {
            return p22Var;
        }
        a73.m196g(fm3.m3701a(nh0Var.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public static byte[] m8865f0(ECPrivateKey eCPrivateKey, ECPublicKey eCPublicKey) throws GeneralSecurityException {
        try {
            if (!s16.m9724h(eCPublicKey.getParams(), eCPrivateKey.getParams())) {
                throw new GeneralSecurityException("invalid public key spec");
            }
            ECPoint w = eCPublicKey.getW();
            s16.m9723g(w, eCPrivateKey.getParams().getCurve());
            PublicKey publicKeyGeneratePublic = ((KeyFactory) wg6.f18314f.f18315a.zza("EC")).generatePublic(new ECPublicKeySpec(w, eCPrivateKey.getParams()));
            KeyAgreement keyAgreement = (KeyAgreement) wg6.f18312d.f18315a.zza("ECDH");
            keyAgreement.init(eCPrivateKey);
            try {
                keyAgreement.doPhase(publicKeyGeneratePublic, true);
                byte[] bArrGenerateSecret = keyAgreement.generateSecret();
                EllipticCurve curve = eCPrivateKey.getParams().getCurve();
                BigInteger bigInteger = new BigInteger(1, bArrGenerateSecret);
                if (bigInteger.signum() == -1 || bigInteger.compareTo(s16.m9717a(curve)) >= 0) {
                    throw new GeneralSecurityException("shared secret is out of range");
                }
                m8849V(bigInteger, true, curve);
                return bArrGenerateSecret;
            } catch (IllegalStateException e) {
                throw new GeneralSecurityException(e);
            }
        } catch (IllegalArgumentException | NullPointerException e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m8866g(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i = 0; i < length; i++) {
            int i2 = (bArr[i] & 240) >>> 4;
            char[] cArr = f13364a;
            sb.append(cArr[i2]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g0 */
    public static void m8867g0(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(i);
        throw new ts3(n32.m7636l(sb, " (0x", hexString, ")"), parcel);
    }

    /* JADX INFO: renamed from: h */
    public static final ld2 m8868h(Context context, l91 l91Var) {
        context.getClass();
        l91Var.getClass();
        String strM8882u = m8882u(context);
        String packageName = context.getPackageName();
        packageName.getClass();
        AndroidUtils.f3031a.getClass();
        String strM2591a = AndroidUtils.m2591a(context);
        if (strM2591a == null) {
            strM2591a = "unknown";
        }
        return new ld2(new md2(strM8882u, packageName, strM2591a, context, null, 16, null), l91Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m8869h0(cs5 cs5Var, SQLiteDatabase sQLiteDatabase) {
        if (cs5Var == null) {
            C0522cg.m1952l("Monitor must not be null");
            return;
        }
        zr5 zr5Var = cs5Var.f3251x;
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            zr5Var.m12035a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zr5Var.m12035a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zr5Var.m12035a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zr5Var.m12035a("Failed to turn on database write permission for owner");
    }

    /* JADX INFO: renamed from: i */
    public static Bundle m8870i(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM8844M);
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m8871j(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM8844M);
        return bArrCreateByteArray;
    }

    /* JADX INFO: renamed from: k */
    public static byte[][] m8872k(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        byte[][] bArr = new byte[i2][];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iM8844M);
        return bArr;
    }

    /* JADX INFO: renamed from: l */
    public static int[] m8873l(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM8844M);
        return iArrCreateIntArray;
    }

    /* JADX INFO: renamed from: m */
    public static Parcelable m8874m(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM8844M);
        return parcelable;
    }

    /* JADX INFO: renamed from: n */
    public static String m8875n(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM8844M);
        return string;
    }

    /* JADX INFO: renamed from: o */
    public static ArrayList m8876o(Parcel parcel, int i) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM8844M);
        return arrayListCreateStringArrayList;
    }

    /* JADX INFO: renamed from: p */
    public static Object[] m8877p(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM8844M);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: q */
    public static ArrayList m8878q(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM8844M = m8844M(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM8844M == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM8844M);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: r */
    public static void m8879r(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new ts3(vc4.m10663p(i, "Overread allowed size end=", new StringBuilder(String.valueOf(i).length() + 26)), parcel);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final x21 m8880s(c64 c64Var, fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return ((((i < 0 || i >= 2) && i != -2) || enumC2805ss != EnumC2805ss.f15666b) && !((i == 0 || i == -3) && enumC2805ss == EnumC2805ss.f15665a)) ? new C2850tw(c64Var, fa0Var, i, enumC2805ss) : c64Var;
    }

    /* JADX INFO: renamed from: t */
    public static int m8881t(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    /* JADX INFO: renamed from: u */
    public static final String m8882u(Context context) {
        context.getClass();
        String path = new File(new File(new File(context.getCacheDir(), "onesignal"), "otel"), "crashes").getPath();
        path.getClass();
        return path;
    }

    /* JADX INFO: renamed from: w */
    public static HashMap m8883w(jd1 jd1Var) {
        h54 h54VarM6459M = jd1Var.m6459M();
        HashMap map = new HashMap();
        map.put("sql", h54VarM6459M.f6370a);
        map.put("arguments", h54VarM6459M.f6371b);
        return map;
    }

    /* JADX INFO: renamed from: x */
    public static C1474gb m8884x(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        C1474gb c1474gbM4098e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new C1474gb((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                c1474gbM4098e = C1474gb.m4098e(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                c1474gbM4098e = null;
            }
            if (c1474gbM4098e != null) {
                return c1474gbM4098e;
            }
        }
        return new C1474gb((Shader) null, (ColorStateList) null, 0);
    }

    /* JADX INFO: renamed from: y */
    public static final void m8885y(fa0 fa0Var, Throwable th) {
        if (th instanceof zm0) {
            th = ((zm0) th).f20621a;
        }
        try {
            ja0 ja0Var = (ja0) fa0Var.get(ia0.f7095a);
            if (ja0Var != null) {
                ja0Var.handleException(fa0Var, th);
            } else {
                g36.m4023i(fa0Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                dc0.m2966G(runtimeException, th);
                th = runtimeException;
            }
            g36.m4023i(fa0Var, th);
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m8886z(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: D */
    public abstract void mo8559D(j64 j64Var);

    /* JADX INFO: renamed from: E */
    public abstract void mo8560E(kr2 kr2Var);

    /* JADX INFO: renamed from: N */
    public abstract void mo2763N(boolean z);

    /* JADX INFO: renamed from: P */
    public abstract void mo4344P(boolean z);

    /* JADX INFO: renamed from: Q */
    public abstract void mo2764Q(boolean z);

    /* JADX INFO: renamed from: v */
    public abstract InputFilter[] mo2766v(InputFilter[] inputFilterArr);

    /* JADX INFO: renamed from: O */
    public void mo4731O(boolean z) {
    }
}
