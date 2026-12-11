package p000;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ep5 implements al5, p46, i46, m26, m46, gn3, r26, dl5, hz5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4529a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ ep5 f4519b = new ep5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ ep5 f4520c = new ep5(1);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ ep5 f4521d = new ep5(3);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ ep5 f4522e = new ep5(4);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ ep5 f4523f = new ep5(5);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ ep5 f4524v = new ep5(6);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ ep5 f4525w = new ep5(7);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ ep5 f4526x = new ep5(10);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ ep5 f4527y = new ep5(11);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ ep5 f4528z = new ep5(12);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ ep5 f4518A = new ep5(23);

    public /* synthetic */ ep5(int i) {
        this.f4529a = i;
    }

    @Override // p000.dl5
    /* JADX INFO: renamed from: a */
    public Object mo3130a(bm0 bm0Var, Class cls) throws GeneralSecurityException {
        int i = 26;
        if (cls.equals(fl5.class)) {
            return cls.cast(AbstractC3062yw.m11768D(bm0Var, new dp5(i)));
        }
        if (cls.equals(gl5.class)) {
            return cls.cast(AbstractC2606oe.m8095l0(bm0Var, new fp5(i)));
        }
        nl5.m7797e("HybridConfigurationV1 can only create HybridEncrypt and HybridDecrypt primitives");
        return null;
    }

    @Override // p000.gn3
    public /* synthetic */ void accept(Object obj, Object obj2) {
        int i = tw5.f16537l;
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        switch (this.f4529a) {
            case 25:
                ex5 ex5Var = (ex5) dc0Var;
                zc6 zc6VarM1425y = bd6.m1425y();
                zc6VarM1425y.m6826e();
                ((bd6) zc6VarM1425y.f9243b).zzf = 0;
                ed6 ed6VarM5801d = ix5.m5801d(ex5Var.f4655j);
                zc6VarM1425y.m6826e();
                bd6.m1424x((bd6) zc6VarM1425y.f9243b, ed6VarM5801d);
                byte[] bArrM3329b = ((e75) ex5Var.f4656k.f17465b).m3329b();
                ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
                zc6VarM1425y.m6826e();
                bd6.m1423w((bd6) zc6VarM1425y.f9243b, ah5VarM11293e);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.HpkePrivateKey", ((bd6) zc6VarM1425y.m6825d()).m9842a(), zm5.f20636e, ix5.m5799b(ex5Var.f4655j.f11447j.f3313d), ex5Var.mo148B0());
            default:
                yw5 yw5Var = (yw5) dc0Var;
                va6 va6VarM11234y = xa6.m11234y();
                va6VarM11234y.m6826e();
                ((xa6) va6VarM11234y.f9243b).zzf = 0;
                cb6 cb6VarM10538d = uy5.m10538d(yw5Var.f20100j);
                va6VarM11234y.m6826e();
                xa6.m11233x((xa6) va6VarM11234y.f9243b, cb6VarM10538d);
                xw5 xw5Var = yw5Var.f20100j.f3951j;
                if (xw5Var.f19251a.equals(vw5.f17927e)) {
                    byte[] bArrM3329b2 = ((e75) yw5Var.f20102l.f17465b).m3329b();
                    ah5 ah5VarM11293e2 = xg5.m11293e(bArrM3329b2, 0, bArrM3329b2.length);
                    va6VarM11234y.m6826e();
                    xa6.m11232w((xa6) va6VarM11234y.f9243b, ah5VarM11293e2);
                } else {
                    byte[] bArrM2962A0 = dc0.m2962A0((BigInteger) yw5Var.f20101k.f9110b, uy5.m10535a(xw5Var.f19251a));
                    ah5 ah5VarM11293e3 = xg5.m11293e(bArrM2962A0, 0, bArrM2962A0.length);
                    va6VarM11234y.m6826e();
                    xa6.m11232w((xa6) va6VarM11234y.f9243b, ah5VarM11293e3);
                }
                return w92.m10899i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((xa6) va6VarM11234y.m6825d()).m9842a(), zm5.f20636e, uy5.m10536b(xw5Var.f19254d), yw5Var.mo148B0());
        }
    }

    @Override // p000.i46
    /* JADX INFO: renamed from: c */
    public um5 mo1599c(jf4 jf4Var) throws GeneralSecurityException {
        ll5 ll5Var;
        switch (this.f4529a) {
            case 8:
                String str = (String) jf4Var.f8404c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ", str));
                    return null;
                }
                try {
                    String strM8121x = oe6.m8118u((xg5) jf4Var.f8403b, hh5.f6619a).m8121x();
                    xm5 xm5Var = (xm5) jf4Var.f8405d;
                    if (xm5Var == xm5.f19065c) {
                        ll5Var = ll5.f10061x;
                    } else {
                        if (xm5Var != xm5.f19067e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
                        }
                        ll5Var = ll5.f10062y;
                    }
                    return new gq5(strM8121x, ll5Var);
                } catch (th5 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
                }
            case 15:
                String str2 = (String) jf4Var.f8404c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ", str2));
                    return null;
                }
                try {
                    z86 z86VarM11900u = z86.m11900u((xg5) jf4Var.f8403b, hh5.f6619a);
                    by3 by3VarM11732b = yo5.m11732b();
                    by3VarM11732b.m1682A(z86VarM11900u.m11904t());
                    by3VarM11732b.m1707x(z86VarM11900u.m11905y().m1889t());
                    by3VarM11732b.m1686E();
                    by3VarM11732b.f1866d = AbstractC2606oe.m8091j0((xm5) jf4Var.f8405d);
                    return by3VarM11732b.m1706w();
                } catch (th5 e2) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e2);
                }
            case 17:
                String str3 = (String) jf4Var.f8404c;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ", str3));
                    return null;
                }
                try {
                    p96 p96VarM8804u = p96.m8804u((xg5) jf4Var.f8403b, hh5.f6619a);
                    if (p96VarM8804u.m8808w() != 0) {
                        nl5.m7797e("Only version 0 parameters are accepted");
                        return null;
                    }
                    bm0 bm0VarM7544b = mp5.m7544b();
                    bm0VarM7544b.m1537M(p96VarM8804u.m8807t());
                    bm0VarM7544b.f1637c = lh0.m7218S((xm5) jf4Var.f8405d);
                    return bm0VarM7544b.m1534J();
                } catch (th5 e3) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e3);
                }
            default:
                String str4 = (String) jf4Var.f8404c;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ", str4));
                    return null;
                }
                try {
                    ga6.m4096t((xg5) jf4Var.f8403b, hh5.f6619a);
                    return new pp5(jd1.m6440m0((xm5) jf4Var.f8405d));
                } catch (th5 e4) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e4);
                }
        }
    }

    @Override // p000.m26
    /* JADX INFO: renamed from: d */
    public dc0 mo1600d(w92 w92Var) throws GeneralSecurityException {
        ll5 ll5Var;
        qo5 qo5Var;
        int i = this.f4529a;
        boolean z = false;
        xm5 xm5Var = xm5.f19067e;
        xm5 xm5Var2 = xm5.f19065c;
        switch (i) {
            case 9:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    C0522cg.m1952l("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    je6 je6VarM6464u = je6.m6464u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (je6VarM6464u.m6468t() != 0) {
                        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(je6VarM6464u)));
                    }
                    String strM8121x = je6VarM6464u.m6469x().m8121x();
                    xm5 xm5Var3 = (xm5) w92Var.f18168e;
                    if (xm5Var3 == xm5Var2) {
                        ll5Var = ll5.f10061x;
                    } else {
                        if (xm5Var3 != xm5Var) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var3)));
                        }
                        ll5Var = ll5.f10062y;
                    }
                    return iq5.m5730E0(new gq5(strM8121x, ll5Var), (Integer) w92Var.f18169f);
                } catch (th5 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
                }
            case 14:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    C0522cg.m1952l("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    c86 c86VarM1869u = c86.m1869u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (c86VarM1869u.m1873t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (c86VarM1869u.m1874y().m6362t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    if (c86VarM1869u.m1875z().m10644u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                    }
                    C0017ab c0017abM9626b = ro5.m9626b();
                    c0017abM9626b.m297l(c86VarM1869u.m1874y().m6364z().mo372b());
                    c0017abM9626b.m300p(c86VarM1869u.m1875z().m10643B().mo372b());
                    c0017abM9626b.m304t(c86VarM1869u.m1874y().m6363y().m9771t());
                    c0017abM9626b.m307w(c86VarM1869u.m1875z().m10642A().m4486t());
                    c0017abM9626b.f183e = u30.m10300r0(c86VarM1869u.m1875z().m10642A().m4487w());
                    c0017abM9626b.f184f = u30.m10297p0((xm5) w92Var.f18168e);
                    ro5 ro5VarM295j = c0017abM9626b.m295j();
                    lb4 lb4Var = new lb4(16, z);
                    lb4Var.f9771c = null;
                    lb4Var.f9772d = null;
                    lb4Var.f9773e = null;
                    lb4Var.f9770b = ro5VarM295j;
                    lb4Var.f9771c = new v45(e75.m3328a(c86VarM1869u.m1874y().m6364z().m11296m()), 2);
                    lb4Var.f9772d = new v45(e75.m3328a(c86VarM1869u.m1875z().m10643B().m11296m()), 2);
                    lb4Var.f9773e = (Integer) w92Var.f18169f;
                    return lb4Var.m7128n();
                } catch (th5 unused) {
                    nl5.m7797e("Parsing AesCtrHmacAeadKey failed");
                    return null;
                }
            case 16:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    C0522cg.m1952l("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    f96 f96VarM3578u = f96.m3578u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (f96VarM3578u.m3582t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    lb4 lb4VarM4239b = gp5.m4239b();
                    lb4VarM4239b.m7134t(f96VarM3578u.m3583x().mo372b());
                    lb4VarM4239b.m7132r();
                    lb4VarM4239b.m7136v();
                    lb4VarM4239b.f9773e = dc0.m3008y0((xm5) w92Var.f18168e);
                    gp5 gp5VarM7129o = lb4VarM4239b.m7129o();
                    jf4 jf4Var = new jf4(22, z);
                    jf4Var.f8404c = null;
                    jf4Var.f8405d = null;
                    jf4Var.f8403b = gp5VarM7129o;
                    jf4Var.f8404c = new v45(e75.m3328a(f96VarM3578u.m3583x().m11296m()), 2);
                    jf4Var.f8405d = (Integer) w92Var.f18169f;
                    return jf4Var.m6488r();
                } catch (th5 unused2) {
                    nl5.m7797e("Parsing AesGcmKey failed");
                    return null;
                }
            case 19:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    C0522cg.m1952l("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    hf6 hf6VarM4510u = hf6.m4510u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (hf6VarM4510u.m4514t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (hf6VarM4510u.m4516z().mo372b() != 32) {
                        throw new GeneralSecurityException("Only 32 byte key size is accepted");
                    }
                    xm5 xm5Var4 = (xm5) w92Var.f18168e;
                    if (xm5Var4 == xm5Var2) {
                        qo5Var = qo5.f14298z;
                    } else {
                        if (xm5Var4 != xm5Var) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var4)));
                        }
                        qo5Var = qo5.f14282A;
                    }
                    return fr5.m3868E0(lr5.m7295b(qo5Var, hf6VarM4510u.m4515y().m9835t()), new v45(e75.m3328a(hf6VarM4510u.m4516z().m11296m()), 2), (Integer) w92Var.f18169f);
                } catch (th5 unused3) {
                    nl5.m7797e("Parsing XAesGcmKey failed");
                    return null;
                }
            default:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    C0522cg.m1952l("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                    return null;
                }
                try {
                    wf6 wf6VarM11007u = wf6.m11007u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (wf6VarM11007u.m11011t() == 0) {
                        return qr5.m9324E0(yk3.m11656s((xm5) w92Var.f18168e), new v45(e75.m3328a(wf6VarM11007u.m11012x().m11296m()), 2), (Integer) w92Var.f18169f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (th5 unused4) {
                    nl5.m7797e("Parsing XChaCha20Poly1305Key failed");
                    return null;
                }
        }
    }

    @Override // p000.hz5
    /* JADX INFO: renamed from: e */
    public byte[] mo3435e(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        if (!lt5.m7305d()) {
            return new bu5(bArr, 0).m1194h(ByteBuffer.wrap(Arrays.copyOfRange(bArr3, i, bArr3.length)), bArr2, bArr4);
        }
        Provider provider = lt5.m7304c().getProvider();
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use ChaCha20Poly1305 in FIPS-mode.");
            return null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "ChaCha20");
        if (bArr3 == null) {
            C0522cg.m1954n("ciphertext is null");
            return null;
        }
        if (bArr2.length != 12) {
            nl5.m7797e("nonce length must be 12 bytes.");
            return null;
        }
        if (bArr3.length < i + 16) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (bArr4.length != 0) {
            cipher.updateAAD(bArr4);
        }
        return cipher.doFinal(bArr3, i, bArr3.length - i);
    }

    @Override // p000.m46
    /* JADX INFO: renamed from: f */
    public jf4 mo1601f(um5 um5Var) throws GeneralSecurityException {
        yv5 yv5Var = (yv5) um5Var;
        zm5 zm5Var = yv5Var.f20050b;
        Map map = jw5.f8761e;
        if (!map.containsKey(zm5Var)) {
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zm5Var)));
        }
        xm5 xm5Var = (xm5) map.get(zm5Var);
        w96 w96VarM11544x = y96.m11544x();
        int i = yv5Var.f20049a;
        w96VarM11544x.m6826e();
        ((y96) w96VarM11544x.f9243b).zze = i;
        return jf4.m6475o("type.googleapis.com/google.crypto.tink.AesSivKey", xm5Var, ((y96) w96VarM11544x.m6825d()).m9842a());
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public Object mo12157zza() throws GeneralSecurityException {
        switch (this.f4529a) {
            case 0:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(16L, 54, "measurement.rb.attribution.max_retry_delay_seconds").get()).longValue());
            case 1:
                List list2 = tq5.f16389a;
                zc5.f20439b.get();
                return (Boolean) bd5.f1463a.m1535K(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get();
            case 2:
            case 8:
            case 9:
            default:
                HashSet hashSet = new HashSet();
                lb4 lb4VarM4239b = gp5.m4239b();
                lb4VarM4239b.m7132r();
                lb4VarM4239b.m7134t(16);
                lb4VarM4239b.m7136v();
                zm5 zm5Var = zm5.f20641y;
                lb4VarM4239b.f9773e = zm5Var;
                hashSet.add(lb4VarM4239b.m7129o());
                lb4 lb4VarM4239b2 = gp5.m4239b();
                lb4VarM4239b2.m7132r();
                lb4VarM4239b2.m7134t(32);
                lb4VarM4239b2.m7136v();
                lb4VarM4239b2.f9773e = zm5Var;
                hashSet.add(lb4VarM4239b2.m7129o());
                C0017ab c0017abM9626b = ro5.m9626b();
                c0017abM9626b.m297l(16);
                c0017abM9626b.m300p(32);
                c0017abM9626b.m307w(16);
                c0017abM9626b.m304t(16);
                qo5 qo5Var = qo5.f14292e;
                c0017abM9626b.f183e = qo5Var;
                po5 po5Var = po5.f13572e;
                c0017abM9626b.f184f = po5Var;
                hashSet.add(c0017abM9626b.m295j());
                C0017ab c0017abM9626b2 = ro5.m9626b();
                c0017abM9626b2.m297l(32);
                c0017abM9626b2.m300p(32);
                c0017abM9626b2.m307w(32);
                c0017abM9626b2.m304t(16);
                c0017abM9626b2.f183e = qo5Var;
                c0017abM9626b2.f184f = po5Var;
                hashSet.add(c0017abM9626b2.m295j());
                hashSet.add(new wr5(ll5.f10050B));
                wx4 wx4VarM11766b = yv5.m11766b();
                wx4VarM11766b.m11112C(64);
                wx4VarM11766b.f18596c = zm5.f20633H;
                hashSet.add(wx4VarM11766b.m11111B());
                return Collections.unmodifiableSet(hashSet);
            case 3:
                List list3 = tq5.f16389a;
                return (Boolean) fe5.f4971a.get();
            case 4:
                List list4 = tq5.f16389a;
                return (Boolean) fg5.f5030a.get();
            case 5:
                List list5 = tq5.f16389a;
                return (Boolean) de5.f3614a.get();
            case 6:
                List list6 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(1000L, 70, "measurement.upload.max_events_per_bundle").get()).longValue());
            case 7:
                List list7 = tq5.f16389a;
                ze5.f20467b.get();
                return (Boolean) bf5.f1500a.m1535K(1, "measurement.rb.attribution.client2", true).get();
            case 10:
                List list8 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 71, "measurement.upload.max_events_per_day").get()).longValue());
            case 11:
                return new Boolean(((Boolean) ne5.f11121b.get()).booleanValue());
            case 12:
                return new Boolean(((Boolean) lf5.f9882a.get()).booleanValue());
        }
    }

    @Override // p000.hz5
    public byte[] zzc() {
        return yz5.f20173k;
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) {
        switch (this.f4529a) {
            case 2:
                return bv5.m1661c((hp5) dc0Var);
            case 13:
                qr5 qr5Var = (qr5) dc0Var;
                e75 e75Var = qr5Var.f14362l;
                v45 v45Var = qr5Var.f14361k;
                if (lt5.m7305d()) {
                    return new vu5(((e75) v45Var.f17465b).m3329b(), e75Var.m3329b(), lt5.m7304c().getProvider());
                }
                return new b75(0, ((e75) v45Var.f17465b).m3329b(), e75Var.m3329b());
            case 21:
                qv5 qv5Var = (qv5) dc0Var;
                wv5.m11103a(qv5Var.f14419j);
                return new ng6(((e75) qv5Var.f14420k.f17465b).m3329b(), qv5Var.f14421l);
            default:
                return jz5.m6647a((nx5) dc0Var);
        }
    }

    @Override // p000.hz5
    public int zza() {
        return 32;
    }
}
