package p000;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.C0104C;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bp5 implements al5, p46, rp0, m46, r26, m26, i46 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ bp5 f1668b = new bp5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ bp5 f1669c = new bp5(1);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ bp5 f1670d = new bp5(2);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ bp5 f1671e = new bp5(3);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ bp5 f1672f = new bp5(8);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ bp5 f1673v = new bp5(12);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1674a;

    public /* synthetic */ bp5(int i) {
        this.f1674a = i;
    }

    /* JADX INFO: renamed from: e */
    public static Cipher m1596e() {
        try {
            Cipher cipher = (Cipher) bv5.f1795a.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e);
        }
    }

    @Override // p000.rp0
    /* JADX INFO: renamed from: a */
    public int mo1597a(Context context, String str, boolean z) {
        return tp0.m10093d(context, str, z);
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        switch (this.f1674a) {
            case 10:
                iq5 iq5Var = (iq5) dc0Var;
                ie6 ie6VarM6466w = je6.m6466w();
                ne6 ne6VarM8117t = oe6.m8117t();
                String str = iq5Var.f7477j.f6088a;
                ne6VarM8117t.m6826e();
                oe6.m8119v((oe6) ne6VarM8117t.f9243b, str);
                oe6 oe6Var = (oe6) ne6VarM8117t.m6825d();
                ie6VarM6466w.m6826e();
                je6.m6465v((je6) ie6VarM6466w.f9243b, oe6Var);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((je6) ie6VarM6466w.m6825d()).m9842a(), zm5.f20638v, vx5.m10783x(iq5Var.f7477j.f6089b), iq5Var.f7479l);
            case 14:
                ho5 ho5Var = (ho5) dc0Var;
                b86 b86VarM1872x = c86.m1872x();
                i86 i86VarM6360w = j86.m6360w();
                q86 q86VarM9769v = s86.m9769v();
                int i = ho5Var.f6735j.f14927c;
                q86VarM9769v.m6826e();
                ((s86) q86VarM9769v.f9243b).zze = i;
                s86 s86Var = (s86) q86VarM9769v.m6825d();
                i86VarM6360w.m6826e();
                j86.m6359v((j86) i86VarM6360w.f9243b, s86Var);
                byte[] bArrM3329b = ((e75) ho5Var.f6736k.f17465b).m3329b();
                ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
                i86VarM6360w.m6826e();
                j86.m6358u((j86) i86VarM6360w.f9243b, ah5VarM11293e);
                j86 j86Var = (j86) i86VarM6360w.m6825d();
                b86VarM1872x.m6826e();
                c86.m1870v((c86) b86VarM1872x.f9243b, j86Var);
                tb6 tb6VarM10640y = vb6.m10640y();
                ro5 ro5Var = ho5Var.f6735j;
                hc6 hc6VarM10309x0 = u30.m10309x0(ro5Var);
                tb6VarM10640y.m6826e();
                vb6.m10639x((vb6) tb6VarM10640y.f9243b, hc6VarM10309x0);
                byte[] bArrM3329b2 = ((e75) ho5Var.f6737l.f17465b).m3329b();
                ah5 ah5VarM11293e2 = xg5.m11293e(bArrM3329b2, 0, bArrM3329b2.length);
                tb6VarM10640y.m6826e();
                vb6.m10638w((vb6) tb6VarM10640y.f9243b, ah5VarM11293e2);
                vb6 vb6Var = (vb6) tb6VarM10640y.m6825d();
                b86VarM1872x.m6826e();
                c86.m1871w((c86) b86VarM1872x.f9243b, vb6Var);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((c86) b86VarM1872x.m6825d()).m9842a(), zm5.f20635d, u30.m10295o0(ro5Var.f14929e), ho5Var.f6739n);
            case 15:
                so5 so5Var = (so5) dc0Var;
                v86 v86VarM10892x = w86.m10892x();
                c96 c96VarM8097m0 = AbstractC2606oe.m8097m0(so5Var.f15619j);
                v86VarM10892x.m6826e();
                w86.m10891w((w86) v86VarM10892x.f9243b, c96VarM8097m0);
                byte[] bArrM3329b3 = ((e75) so5Var.f15620k.f17465b).m3329b();
                ah5 ah5VarM11293e3 = xg5.m11293e(bArrM3329b3, 0, bArrM3329b3.length);
                v86VarM10892x.m6826e();
                w86.m10890v((w86) v86VarM10892x.f9243b, ah5VarM11293e3);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.AesEaxKey", ((w86) v86VarM10892x.m6825d()).m9842a(), zm5.f20635d, AbstractC2606oe.m8093k0(so5Var.f15619j.f19899d), so5Var.f15622m);
            case 23:
                qv5 qv5Var = (qv5) dc0Var;
                r96 r96VarM9780w = s96.m9780w();
                byte[] bArrM3329b4 = ((e75) qv5Var.f14420k.f17465b).m3329b();
                ah5 ah5VarM11293e4 = xg5.m11293e(bArrM3329b4, 0, bArrM3329b4.length);
                r96VarM9780w.m6826e();
                s96.m9779v((s96) r96VarM9780w.f9243b, ah5VarM11293e4);
                ah5 ah5VarM9842a = ((s96) r96VarM9780w.m6825d()).m9842a();
                zm5 zm5Var = zm5.f20635d;
                zm5 zm5Var2 = qv5Var.f14419j.f20050b;
                Map map = jw5.f8761e;
                if (map.containsKey(zm5Var2)) {
                    return w92.m10899i("type.googleapis.com/google.crypto.tink.AesSivKey", ah5VarM9842a, zm5Var, (xm5) map.get(zm5Var2), qv5Var.f14422m);
                }
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zm5Var2)));
            case 25:
                nx5 nx5Var = (nx5) dc0Var;
                return w92.m10899i("type.googleapis.com/google.crypto.tink.HpkePublicKey", ix5.m5801d(nx5Var).m9842a(), zm5.f20637f, ix5.m5799b(nx5Var.f11447j.f3313d), nx5Var.f11450m);
            default:
                dx5 dx5Var = (dx5) dc0Var;
                return w92.m10899i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", uy5.m10538d(dx5Var).m9842a(), zm5.f20637f, uy5.m10536b(dx5Var.f3951j.f19254d), dx5Var.f3955n);
        }
    }

    @Override // p000.i46
    /* JADX INFO: renamed from: c */
    public um5 mo1599c(jf4 jf4Var) throws GeneralSecurityException {
        qo5 qo5Var;
        switch (this.f1674a) {
            case 16:
                String str = (String) jf4Var.f8404c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ", str));
                    return null;
                }
                try {
                    i96 i96VarM4879u = i96.m4879u((xg5) jf4Var.f8403b, hh5.f6619a);
                    if (i96VarM4879u.m4883w() != 0) {
                        nl5.m7797e("Only version 0 parameters are accepted");
                        return null;
                    }
                    lb4 lb4VarM4239b = gp5.m4239b();
                    lb4VarM4239b.m7134t(i96VarM4879u.m4882t());
                    lb4VarM4239b.m7132r();
                    lb4VarM4239b.m7136v();
                    lb4VarM4239b.f9773e = dc0.m3008y0((xm5) jf4Var.f8405d);
                    return lb4VarM4239b.m7129o();
                } catch (th5 e) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
                }
            case 17:
            case 18:
            default:
                String str2 = (String) jf4Var.f8404c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to AesSivParameters.parseParameters: ", str2));
                    return null;
                }
                try {
                    y96 y96VarM11542u = y96.m11542u((xg5) jf4Var.f8403b, hh5.f6619a);
                    if (y96VarM11542u.m11546w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    wx4 wx4VarM11766b = yv5.m11766b();
                    wx4VarM11766b.m11112C(y96VarM11542u.m11545t());
                    wx4VarM11766b.f18596c = jw5.m6606a((xm5) jf4Var.f8405d);
                    return wx4VarM11766b.m11111B();
                } catch (th5 e2) {
                    throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e2);
                }
            case 19:
                String str3 = (String) jf4Var.f8404c;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ", str3));
                    return null;
                }
                try {
                    nf6 nf6VarM7727u = nf6.m7727u((xg5) jf4Var.f8403b, hh5.f6619a);
                    if (nf6VarM7727u.m7730t() != 0) {
                        nl5.m7797e("Only version 0 parameters are accepted");
                        return null;
                    }
                    xm5 xm5Var = (xm5) jf4Var.f8405d;
                    if (xm5Var == xm5.f19065c) {
                        qo5Var = qo5.f14298z;
                    } else {
                        if (xm5Var != xm5.f19067e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
                        }
                        qo5Var = qo5.f14282A;
                    }
                    return lr5.m7295b(qo5Var, nf6VarM7727u.m7731x().m9835t());
                } catch (th5 e3) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e3);
                }
            case 20:
                String str4 = (String) jf4Var.f8404c;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ", str4));
                    return null;
                }
                try {
                    if (bg6.m1461u((xg5) jf4Var.f8403b, hh5.f6619a).m1463t() == 0) {
                        return new wr5(yk3.m11656s((xm5) jf4Var.f8405d));
                    }
                    nl5.m7797e("Only version 0 parameters are accepted");
                    return null;
                } catch (th5 e4) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e4);
                }
        }
    }

    @Override // p000.m26
    /* JADX INFO: renamed from: d */
    public dc0 mo1600d(w92 w92Var) throws GeneralSecurityException {
        switch (this.f1674a) {
            case 13:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    C0522cg.m1952l("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    xe6 xe6VarM11268u = xe6.m11268u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (xe6VarM11268u.m11272t() != 0) {
                        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(xe6VarM11268u)));
                    }
                    bf6 bf6VarM11273x = xe6VarM11268u.m11273x();
                    xm5 xm5Var = (xm5) w92Var.f18168e;
                    xm5 xm5Var2 = xm5.f19065c;
                    if (xm5Var != xm5Var2 && xm5Var != (xm5Var2 = xm5.f19067e)) {
                        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(xm5Var)));
                    }
                    return nq5.m7814E0(g36.m4038y(bf6VarM11273x, xm5Var2), (Integer) w92Var.f18169f);
                } catch (th5 e) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
                }
            case 26:
                String str = (String) w92Var.f18165b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: ", str));
                    return null;
                }
                try {
                    bd6 bd6VarM1421u = bd6.m1421u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (bd6VarM1421u.m1427t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ed6 ed6VarM1428z = bd6VarM1421u.m1428z();
                    if (ed6VarM1428z.m3369u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    cx5 cx5VarM5800c = ix5.m5800c((xm5) w92Var.f18168e, ed6VarM1428z.m3370z());
                    bx5 bx5Var = cx5VarM5800c.f3310a;
                    return ex5.m3478E0(nx5.m7891E0(cx5VarM5800c, ix5.m5798a(bx5Var, ed6VarM1428z.m3368C().m11296m()), (Integer) w92Var.f18169f), new v45(e75.m3328a(dc0.m2962A0(dc0.m3005u0(bd6VarM1421u.m1426A().m11296m()), yz5.m11822c(bx5Var))), 2));
                } catch (th5 unused) {
                    nl5.m7797e("Parsing HpkePrivateKey failed");
                    return null;
                }
            default:
                String str2 = (String) w92Var.f18165b;
                Integer num = (Integer) w92Var.f18169f;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: ", str2));
                    return null;
                }
                try {
                    xa6 xa6VarM11230u = xa6.m11230u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (xa6VarM11230u.m11236t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    cb6 cb6VarM11237z = xa6VarM11230u.m11237z();
                    if (cb6VarM11237z.m1918u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    xw5 xw5VarM10537c = uy5.m10537c((xm5) w92Var.f18168e, cb6VarM11237z.m1919z());
                    return xw5VarM10537c.f19251a.equals(vw5.f17927e) ? yw5.m11804G0(dx5.m3234G0(xw5VarM10537c, e75.m3328a(cb6VarM11237z.m1916D().m11296m()), num), new v45(e75.m3328a(xa6VarM11230u.m11235A().m11296m()), 2)) : yw5.m11803F0(dx5.m3233F0(xw5VarM10537c, new ECPoint(dc0.m3005u0(cb6VarM11237z.m1916D().m11296m()), dc0.m3005u0(cb6VarM11237z.m1917t().m11296m())), num), new kd1(dc0.m3005u0(xa6VarM11230u.m11235A().m11296m()), 28));
                } catch (IllegalArgumentException | th5 unused2) {
                    nl5.m7797e("Parsing EcdsaPrivateKey failed");
                    return null;
                }
        }
    }

    @Override // p000.m46
    /* JADX INFO: renamed from: f */
    public jf4 mo1601f(um5 um5Var) throws GeneralSecurityException {
        xm5 xm5Var;
        switch (this.f1674a) {
            case 9:
                gq5 gq5Var = (gq5) um5Var;
                xm5 xm5VarM10783x = vx5.m10783x(gq5Var.f6089b);
                ne6 ne6VarM8117t = oe6.m8117t();
                String str = gq5Var.f6088a;
                ne6VarM8117t.m6826e();
                oe6.m8119v((oe6) ne6VarM8117t.f9243b, str);
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.KmsAeadKey", xm5VarM10783x, ((oe6) ne6VarM8117t.m6825d()).m9842a());
            case 11:
                mq5 mq5Var = (mq5) um5Var;
                po5 po5Var = mq5Var.f10742a;
                if (po5.f13576x == po5Var) {
                    xm5Var = xm5.f19065c;
                } else {
                    if (po5.f13577y != po5Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(po5Var)));
                    }
                    xm5Var = xm5.f19067e;
                }
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", xm5Var, g36.m4013B(mq5Var).m9842a());
            case 17:
                mp5 mp5Var = (mp5) um5Var;
                xm5 xm5VarM7217R = lh0.m7217R(mp5Var.f10732b);
                o96 o96VarM8806x = p96.m8806x();
                int i = mp5Var.f10731a;
                o96VarM8806x.m6826e();
                ((p96) o96VarM8806x.f9243b).zze = i;
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.AesGcmSivKey", xm5VarM7217R, ((p96) o96VarM8806x.m6825d()).m9842a());
            default:
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", jd1.m6436k0(((pp5) um5Var).f13584a), ga6.m4097u().m9842a());
        }
    }

    @Override // p000.rp0
    /* JADX INFO: renamed from: g */
    public int mo1602g(Context context, String str) {
        return tp0.m10091a(context, str);
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f1674a) {
            case 0:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, 75, "measurement.upload.max_batch_size").get()).longValue());
            case 1:
                List list2 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(0L, 25, "measurement.rb.attribution.max_trigger_uris_queried_at_once").get()).longValue());
            case 2:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(C0104C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 30, "measurement.rb.attribution.notify_app_delay_millis").get()).longValue());
            case 3:
                List list4 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, 66, "measurement.upload.max_bundle_size").get()).longValue());
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                return new Boolean(((Boolean) ve5.f17636a.get()).booleanValue());
            case 8:
                List list5 = tq5.f16389a;
                ze5.f20467b.get();
                return (Boolean) bf5.f1500a.m1535K(7, "measurement.rb.attribution.enable_trigger_redaction", true).get();
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        switch (this.f1674a) {
            case 4:
                np5 np5Var = (np5) dc0Var;
                e75 e75Var = np5Var.f11300l;
                v45 v45Var = np5Var.f11299k;
                if (lt5.m7305d()) {
                    return new lt5(((e75) v45Var.f17465b).m3329b(), e75Var.m3329b(), lt5.m7304c().getProvider());
                }
                return new b75(4, ((e75) v45Var.f17465b).m3329b(), e75Var.m3329b());
            case 6:
                iq5 iq5Var = (iq5) dc0Var;
                gq5 gq5Var = iq5Var.f7477j;
                om5.m8550a(gq5Var.f6088a);
                return new b75(j16.m6226a(gq5Var.f6088a), iq5Var.f7478k.m3329b());
            case 7:
                nq5 nq5Var = (nq5) dc0Var;
                mq5 mq5Var = nq5Var.f11310j;
                String str = mq5Var.f10743b;
                go5 go5Var = mq5Var.f10745d;
                om5.m8550a(str);
                g16 g16VarM6226a = j16.m6226a(str);
                byte[] bArr = cq5.f3209d;
                try {
                    return new b75(new cq5(od6.m8038v(jd1.m6442n0(go5Var), hh5.f6619a), g16VarM6226a), nq5Var.f11311k.m3329b());
                } catch (th5 e) {
                    throw new GeneralSecurityException(e);
                }
            case 24:
                return sg6.m9844b((yw5) dc0Var);
            default:
                xp0 xp0Var = xp0.f19108v;
                w92 w92Var = ((a36) dc0Var).f67j;
                a36.m147D0(w92Var, xp0Var);
                return new xz5((gl5) j26.f8132d.m6234a(gl5.class, (String) w92Var.f18165b).m10836a((xg5) w92Var.f18166c), jd1.m6430h0((xm5) w92Var.f18168e, (Integer) w92Var.f18169f).m3329b());
        }
    }
}
