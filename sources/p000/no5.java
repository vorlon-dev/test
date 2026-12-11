package p000;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class no5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11290a;

    public /* synthetic */ no5(int i) {
        this.f11290a = i;
    }

    /* JADX INFO: renamed from: a */
    public final dc0 m7807a(um5 um5Var, Integer num) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        vg6 vg6Var;
        byte[] bArr;
        e75 e75VarM3328a;
        v45 v45Var;
        boolean z = false;
        switch (this.f11290a) {
            case 0:
                ro5 ro5Var = (ro5) um5Var;
                int i = ro5Var.f14925a;
                int i2 = 16;
                if (i != 16 && i != 32) {
                    nl5.m7797e("AES key size must be 16 or 32 bytes");
                    return null;
                }
                lb4 lb4Var = new lb4(i2, z);
                lb4Var.f9771c = null;
                lb4Var.f9772d = null;
                lb4Var.f9770b = ro5Var;
                lb4Var.f9773e = num;
                lb4Var.f9771c = v45.m10573a(i);
                lb4Var.f9772d = v45.m10573a(ro5Var.f14926b);
                return lb4Var.m7128n();
            case 1:
                yo5 yo5Var = (yo5) um5Var;
                int i3 = yo5Var.f19896a;
                if (i3 == 24) {
                    nl5.m7797e("192 bit AES EAX Parameters are not valid");
                    return null;
                }
                jf4 jf4Var = new jf4(21, z);
                jf4Var.f8404c = null;
                jf4Var.f8403b = yo5Var;
                jf4Var.f8405d = num;
                jf4Var.f8404c = v45.m10573a(i3);
                return jf4Var.m6487q();
            case 2:
                gp5 gp5Var = (gp5) um5Var;
                int i4 = gp5Var.f6063a;
                if (i4 == 24) {
                    nl5.m7797e("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                jf4 jf4Var2 = new jf4(22, z);
                jf4Var2.f8404c = null;
                jf4Var2.f8403b = gp5Var;
                jf4Var2.f8405d = num;
                jf4Var2.f8404c = v45.m10573a(i4);
                return jf4Var2.m6488r();
            case 3:
                mp5 mp5Var = (mp5) um5Var;
                jf4 jf4Var3 = new jf4(23, z);
                jf4Var3.f8404c = null;
                jf4Var3.f8403b = mp5Var;
                jf4Var3.f8405d = num;
                jf4Var3.f8404c = v45.m10573a(mp5Var.f10731a);
                return jf4Var3.m6489s();
            case 4:
                return np5.m7808E0(((pp5) um5Var).f13584a, v45.m10573a(32), num);
            case 5:
                return iq5.m5730E0((gq5) um5Var, num);
            case 6:
                return nq5.m7814E0((mq5) um5Var, num);
            case 7:
                return fr5.m3868E0((lr5) um5Var, v45.m10573a(32), num);
            case 8:
                return qr5.m9324E0(((wr5) um5Var).f18516a, v45.m10573a(32), num);
            case 9:
                yv5 yv5Var = (yv5) um5Var;
                wv5.m11103a(yv5Var);
                jf4 jf4Var4 = new jf4(25, z);
                jf4Var4.f8404c = null;
                jf4Var4.f8403b = yv5Var;
                jf4Var4.f8405d = num;
                jf4Var4.f8404c = v45.m10573a(yv5Var.f20049a);
                return jf4Var4.m6490t();
            case 10:
                xw5 xw5Var = (xw5) um5Var;
                vw5 vw5Var = xw5Var.f19251a;
                if (vw5Var == vw5.f17924b) {
                    eCParameterSpec = s16.f15128a;
                } else if (vw5Var == vw5.f17925c) {
                    eCParameterSpec = s16.f15129b;
                } else {
                    if (vw5Var != vw5.f17926d) {
                        throw new GeneralSecurityException("Unsupported curve type: ".concat(String.valueOf(vw5Var)));
                    }
                    eCParameterSpec = s16.f15130c;
                }
                KeyPair keyPairM8850W = pd6.m8850W(eCParameterSpec);
                return yw5.m11803F0(dx5.m3233F0(xw5Var, ((ECPublicKey) keyPairM8850W.getPublic()).getW(), num), new kd1(((ECPrivateKey) keyPairM8850W.getPrivate()).getS(), 28));
            case 11:
                cx5 cx5Var = (cx5) um5Var;
                bx5 bx5Var = cx5Var.f3310a;
                if (bx5Var.equals(bx5.f1850g)) {
                    byte[] bArrM9068H = q65.m9068H();
                    v45Var = new v45(e75.m3328a(bArrM9068H), 2);
                    e75VarM3328a = e75.m3328a(q65.m9069I(bArrM9068H));
                } else {
                    bx5 bx5Var2 = bx5.f1849f;
                    bx5 bx5Var3 = bx5.f1848e;
                    bx5 bx5Var4 = bx5.f1847d;
                    if (bx5Var != bx5Var4 && bx5Var != bx5Var3 && bx5Var != bx5Var2) {
                        if (bx5Var != bx5.f1851h) {
                            nl5.m7797e("Unknown KEM ID");
                            return null;
                        }
                        Provider providerM4202Q = gk5.m4202Q();
                        if (providerM4202Q == null) {
                            nl5.m7797e("Can't generate X-Wing key as Conscrypt is not available");
                            return null;
                        }
                        try {
                            if (KeyFactory.getInstance("XWING", providerM4202Q).getKeySpec(KeyPairGenerator.getInstance("XWING", providerM4202Q).generateKeyPair().getPublic(), rz5.class) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e) {
                            throw new GeneralSecurityException("Can't generate X-Wing key", e);
                        }
                    }
                    byte[] bArr2 = yz5.f20163a;
                    if (bx5Var == bx5Var4) {
                        vg6Var = vg6.f17676a;
                    } else if (bx5Var == bx5Var3) {
                        vg6Var = vg6.f17677b;
                    } else {
                        if (bx5Var != bx5Var2) {
                            nl5.m7797e("Unrecognized NIST HPKE KEM identifier");
                            return null;
                        }
                        vg6Var = vg6.f17678c;
                    }
                    KeyPair keyPairM8850W2 = pd6.m8850W(pd6.m8851X(vg6Var));
                    ECPoint w = ((ECPublicKey) keyPairM8850W2.getPublic()).getW();
                    EllipticCurve curve = pd6.m8851X(vg6Var).getCurve();
                    s16.m9723g(w, curve);
                    int iM8847T = pd6.m8847T(curve);
                    ug6 ug6Var = ug6.f17012a;
                    int iOrdinal = ug6Var.ordinal();
                    if (iOrdinal == 0) {
                        int i5 = (iM8847T * 2) + 1;
                        byte[] bArr3 = new byte[i5];
                        byte[] bArrM3009z0 = dc0.m3009z0(w.getAffineX());
                        byte[] bArrM3009z1 = dc0.m3009z0(w.getAffineY());
                        System.arraycopy(bArrM3009z1, 0, bArr3, i5 - bArrM3009z1.length, bArrM3009z1.length);
                        System.arraycopy(bArrM3009z0, 0, bArr3, (iM8847T + 1) - bArrM3009z0.length, bArrM3009z0.length);
                        bArr3[0] = 4;
                        bArr = bArr3;
                    } else if (iOrdinal == 1) {
                        int i6 = iM8847T + 1;
                        bArr = new byte[i6];
                        byte[] bArrM3009z2 = dc0.m3009z0(w.getAffineX());
                        System.arraycopy(bArrM3009z2, 0, bArr, i6 - bArrM3009z2.length, bArrM3009z2.length);
                        bArr[0] = (byte) (w.getAffineY().testBit(0) ? 3 : 2);
                    } else {
                        if (iOrdinal != 2) {
                            throw new GeneralSecurityException("invalid format:".concat(String.valueOf(ug6Var)));
                        }
                        int i7 = iM8847T * 2;
                        bArr = new byte[i7];
                        byte[] bArrM3009z3 = dc0.m3009z0(w.getAffineX());
                        if (bArrM3009z3.length > iM8847T) {
                            bArrM3009z3 = Arrays.copyOfRange(bArrM3009z3, bArrM3009z3.length - iM8847T, bArrM3009z3.length);
                        }
                        byte[] bArrM3009z4 = dc0.m3009z0(w.getAffineY());
                        if (bArrM3009z4.length > iM8847T) {
                            bArrM3009z4 = Arrays.copyOfRange(bArrM3009z4, bArrM3009z4.length - iM8847T, bArrM3009z4.length);
                        }
                        System.arraycopy(bArrM3009z4, 0, bArr, i7 - bArrM3009z4.length, bArrM3009z4.length);
                        System.arraycopy(bArrM3009z3, 0, bArr, iM8847T - bArrM3009z3.length, bArrM3009z3.length);
                    }
                    e75VarM3328a = e75.m3328a(bArr);
                    v45Var = new v45(e75.m3328a(dc0.m2962A0(((ECPrivateKey) keyPairM8850W2.getPrivate()).getS(), yz5.m11822c(bx5Var))), 2);
                }
                return ex5.m3478E0(nx5.m7891E0(cx5Var, e75VarM3328a, num), v45Var);
            case 12:
                jf4 jf4Var5 = ((h36) um5Var).f6337a;
                j26 j26Var = j26.f8132d;
                String str = (String) jf4Var5.f8404c;
                w26 w26VarM6238e = j26Var.m6238e(str);
                if (!((Boolean) j26Var.f8134b.get(str)).booleanValue()) {
                    nl5.m7797e("Creating new keys is not allowed.");
                    return null;
                }
                jf4 jf4VarM6475o = jf4.m6475o(w26VarM6238e.f18039a, xm5.f19067e, (xg5) jf4Var5.f8403b);
                y36 y36Var = y36.f19368b;
                dc0 dc0VarM8731a = p36.f13117b.m8731a(y36Var.m11481b(jf4VarM6475o), null);
                xp0 xp0Var = xp0.f19108v;
                w92 w92VarMo1585b = ((i56) y36Var.f19369a.get()).mo1585b(dc0VarM8731a);
                hd6 hd6VarM4905t = id6.m4905t();
                String str2 = (String) w92VarMo1585b.f18165b;
                hd6VarM4905t.m6826e();
                id6.m4907v((id6) hd6VarM4905t.f9243b, str2);
                xg5 xg5Var = (xg5) w92VarMo1585b.f18166c;
                hd6VarM4905t.m6826e();
                id6.m4908w((id6) hd6VarM4905t.f9243b, xg5Var);
                int iM6428f0 = jd1.m6428f0((zm5) w92VarMo1585b.f18167d);
                hd6VarM4905t.m6826e();
                id6.m4906u((id6) hd6VarM4905t.f9243b, iM6428f0);
                id6 id6Var = (id6) hd6VarM4905t.m6825d();
                return new a36(w92.m10899i(id6Var.m4910A(), id6Var.m4912z(), jd1.m6438l0(id6Var.m4911x()), (xm5) jf4Var5.f8405d, num), xp0Var);
            case 13:
                w56 w56Var = (w56) um5Var;
                int i8 = w56Var.f18072a;
                if (i8 != 32) {
                    nl5.m7797e("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                o36 o36Var = new o36(2);
                o36Var.f11583d = null;
                o36Var.f11582c = null;
                o36Var.f11581b = w56Var;
                o36Var.f11583d = v45.m10573a(i8);
                o36Var.f11582c = num;
                return o36Var.m7952a();
            default:
                d66 d66Var = (d66) um5Var;
                o36 o36Var2 = new o36(4);
                o36Var2.f11583d = null;
                o36Var2.f11582c = null;
                o36Var2.f11581b = d66Var;
                o36Var2.f11583d = v45.m10573a(d66Var.f3483a);
                o36Var2.f11582c = num;
                return o36Var2.m7954d();
        }
    }
}
