package p000;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fp5 implements al5, r26, m46, m26, p46, a56 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5320a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ fp5 f5310b = new fp5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ fp5 f5311c = new fp5(1);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ fp5 f5312d = new fp5(2);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ fp5 f5313e = new fp5(3);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ fp5 f5314f = new fp5(4);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ fp5 f5315v = new fp5(5);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ fp5 f5316w = new fp5(6);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ fp5 f5317x = new fp5(7);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ fp5 f5318y = new fp5(8);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ fp5 f5319z = new fp5(9);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ fp5 f5308A = new fp5(10);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ fp5 f5309B = new fp5(12);

    public /* synthetic */ fp5(int i) {
        this.f5320a = i;
    }

    @Override // p000.r26, p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        xm5 xm5Var;
        switch (this.f5320a) {
            case 11:
                nq5 nq5Var = (nq5) dc0Var;
                ve6 ve6VarM11270w = xe6.m11270w();
                bf6 bf6VarM4013B = g36.m4013B(nq5Var.f11310j);
                ve6VarM11270w.m6826e();
                xe6.m11269v((xe6) ve6VarM11270w.f9243b, bf6VarM4013B);
                ah5 ah5VarM9842a = ((xe6) ve6VarM11270w.m6825d()).m9842a();
                zm5 zm5Var = zm5.f20638v;
                po5 po5Var = nq5Var.f11310j.f10742a;
                if (po5.f13576x == po5Var) {
                    xm5Var = xm5.f19065c;
                } else {
                    if (po5.f13577y != po5Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(po5Var)));
                    }
                    xm5Var = xm5.f19067e;
                }
                return w92.m10899i("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ah5VarM9842a, zm5Var, xm5Var, nq5Var.f11312l);
            case 16:
                zo5 zo5Var = (zo5) dc0Var;
                dc0.m2963C0(zo5Var.f20665j);
                e96 e96VarM3580w = f96.m3580w();
                byte[] bArrM3329b = ((e75) zo5Var.f20666k.f17465b).m3329b();
                ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
                e96VarM3580w.m6826e();
                f96.m3579v((f96) e96VarM3580w.f9243b, ah5VarM11293e);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.AesGcmKey", ((f96) e96VarM3580w.m6825d()).m9842a(), zm5.f20635d, dc0.m3007x0(zo5Var.f20665j.f6066d), zo5Var.f20668m);
            case 19:
                fr5 fr5Var = (fr5) dc0Var;
                gf6 gf6VarM4513x = hf6.m4513x();
                byte[] bArrM3329b2 = ((e75) fr5Var.f5353k.f17465b).m3329b();
                ah5 ah5VarM11293e2 = xg5.m11293e(bArrM3329b2, 0, bArrM3329b2.length);
                gf6VarM4513x.m6826e();
                hf6.m4511v((hf6) gf6VarM4513x.f9243b, ah5VarM11293e2);
                qf6 qf6VarM9833v = sf6.m9833v();
                lr5 lr5Var = fr5Var.f5352j;
                int i = lr5Var.f10152b;
                qf6VarM9833v.m6826e();
                ((sf6) qf6VarM9833v.f9243b).zze = i;
                sf6 sf6Var = (sf6) qf6VarM9833v.m6825d();
                gf6VarM4513x.m6826e();
                hf6.m4512w((hf6) gf6VarM4513x.f9243b, sf6Var);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((hf6) gf6VarM4513x.m6825d()).m9842a(), zm5.f20635d, t93.m9965I(lr5Var.f10151a), fr5Var.f5355m);
            default:
                qr5 qr5Var = (qr5) dc0Var;
                uf6 uf6VarM11009w = wf6.m11009w();
                byte[] bArrM3329b3 = ((e75) qr5Var.f14361k.f17465b).m3329b();
                ah5 ah5VarM11293e3 = xg5.m11293e(bArrM3329b3, 0, bArrM3329b3.length);
                uf6VarM11009w.m6826e();
                wf6.m11008v((wf6) uf6VarM11009w.f9243b, ah5VarM11293e3);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((wf6) uf6VarM11009w.m6825d()).m9842a(), zm5.f20635d, yk3.m11657t(qr5Var.f14360j.f18516a), qr5Var.f14363m);
        }
    }

    @Override // p000.m26
    /* JADX INFO: renamed from: d */
    public dc0 mo1600d(w92 w92Var) throws GeneralSecurityException {
        boolean z = false;
        switch (this.f5320a) {
            case 15:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    C0522cg.m1952l("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                    return null;
                }
                try {
                    w86 w86VarM10889u = w86.m10889u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (w86VarM10889u.m10893t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    by3 by3VarM11732b = yo5.m11732b();
                    by3VarM11732b.m1682A(w86VarM10889u.m10895z().mo372b());
                    by3VarM11732b.m1707x(w86VarM10889u.m10894y().m1889t());
                    by3VarM11732b.m1686E();
                    by3VarM11732b.f1866d = AbstractC2606oe.m8091j0((xm5) w92Var.f18168e);
                    yo5 yo5VarM1706w = by3VarM11732b.m1706w();
                    jf4 jf4Var = new jf4(21, z);
                    jf4Var.f8404c = null;
                    jf4Var.f8405d = null;
                    jf4Var.f8403b = yo5VarM1706w;
                    jf4Var.f8404c = new v45(e75.m3328a(w86VarM10889u.m10895z().m11296m()), 2);
                    jf4Var.f8405d = (Integer) w92Var.f18169f;
                    return jf4Var.m6487q();
                } catch (th5 unused) {
                    nl5.m7797e("Parsing AesEaxKey failed");
                    return null;
                }
            case 17:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    C0522cg.m1952l("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                    return null;
                }
                try {
                    m96 m96VarM7428u = m96.m7428u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (m96VarM7428u.m7432t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    bm0 bm0VarM7544b = mp5.m7544b();
                    bm0VarM7544b.m1537M(m96VarM7428u.m7433x().mo372b());
                    bm0VarM7544b.f1637c = lh0.m7218S((xm5) w92Var.f18168e);
                    mp5 mp5VarM1534J = bm0VarM7544b.m1534J();
                    jf4 jf4Var2 = new jf4(23, z);
                    jf4Var2.f8404c = null;
                    jf4Var2.f8405d = null;
                    jf4Var2.f8403b = mp5VarM1534J;
                    jf4Var2.f8404c = new v45(e75.m3328a(m96VarM7428u.m7433x().m11296m()), 2);
                    jf4Var2.f8405d = (Integer) w92Var.f18169f;
                    return jf4Var2.m6489s();
                } catch (th5 unused2) {
                    nl5.m7797e("Parsing AesGcmSivKey failed");
                    return null;
                }
            case 18:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    C0522cg.m1952l("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                    return null;
                }
                try {
                    ca6 ca6VarM1896u = ca6.m1896u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (ca6VarM1896u.m1900t() == 0) {
                        return np5.m7808E0(jd1.m6440m0((xm5) w92Var.f18168e), new v45(e75.m3328a(ca6VarM1896u.m1901x().m11296m()), 2), (Integer) w92Var.f18169f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (th5 unused3) {
                    nl5.m7797e("Parsing ChaCha20Poly1305Key failed");
                    return null;
                }
            case 22:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    C0522cg.m1952l("Wrong type URL in call to AesSivParameters.parseParameters");
                    return null;
                }
                try {
                    s96 s96VarM9778u = s96.m9778u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (s96VarM9778u.m9782t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    wx4 wx4VarM11766b = yv5.m11766b();
                    wx4VarM11766b.m11112C(s96VarM9778u.m9783x().mo372b());
                    wx4VarM11766b.f18596c = jw5.m6606a((xm5) w92Var.f18168e);
                    yv5 yv5VarM11111B = wx4VarM11766b.m11111B();
                    jf4 jf4Var3 = new jf4(25, z);
                    jf4Var3.f8404c = null;
                    jf4Var3.f8405d = null;
                    jf4Var3.f8403b = yv5VarM11111B;
                    jf4Var3.f8404c = new v45(e75.m3328a(s96VarM9778u.m9783x().m11296m()), 2);
                    jf4Var3.f8405d = (Integer) w92Var.f18169f;
                    return jf4Var3.m6490t();
                } catch (th5 unused4) {
                    nl5.m7797e("Parsing AesSivKey failed");
                    return null;
                }
            case 25:
                String str = (String) w92Var.f18165b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.HpkePublicKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: ", str));
                    return null;
                }
                try {
                    ed6 ed6VarM3364v = ed6.m3364v((xg5) w92Var.f18166c, hh5.f6619a);
                    if (ed6VarM3364v.m3369u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    cx5 cx5VarM5800c = ix5.m5800c((xm5) w92Var.f18168e, ed6VarM3364v.m3370z());
                    return nx5.m7891E0(cx5VarM5800c, ix5.m5798a(cx5VarM5800c.f3310a, ed6VarM3364v.m3368C().m11296m()), (Integer) w92Var.f18169f);
                } catch (th5 unused5) {
                    nl5.m7797e("Parsing HpkePublicKey failed");
                    return null;
                }
            default:
                String str2 = (String) w92Var.f18165b;
                Integer num = (Integer) w92Var.f18169f;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: ", str2));
                    return null;
                }
                try {
                    cb6 cb6VarM1912v = cb6.m1912v((xg5) w92Var.f18166c, hh5.f6619a);
                    if (cb6VarM1912v.m1918u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    xw5 xw5VarM10537c = uy5.m10537c((xm5) w92Var.f18168e, cb6VarM1912v.m1919z());
                    if (!xw5VarM10537c.f19251a.equals(vw5.f17927e)) {
                        return dx5.m3233F0(xw5VarM10537c, new ECPoint(dc0.m3005u0(cb6VarM1912v.m1916D().m11296m()), dc0.m3005u0(cb6VarM1912v.m1917t().m11296m())), num);
                    }
                    if (cb6VarM1912v.m1917t().mo372b() == 0) {
                        return dx5.m3234G0(xw5VarM10537c, e75.m3328a(cb6VarM1912v.m1916D().m11296m()), num);
                    }
                    throw new GeneralSecurityException("Y must be empty for X25519 points");
                } catch (IllegalArgumentException | th5 unused6) {
                    nl5.m7797e("Parsing EcdsaPublicKey failed");
                    return null;
                }
        }
    }

    @Override // p000.a56
    /* JADX INFO: renamed from: e */
    public Object mo175e(em5 em5Var) throws GeneralSecurityException {
        dc0 dc0VarM3424a = em5Var.m3424a();
        if (dc0VarM3424a instanceof yw5) {
            return sg6.m9844b((yw5) dc0VarM3424a);
        }
        if (dc0VarM3424a instanceof ex5) {
            return mz5.m7605b((ex5) dc0VarM3424a);
        }
        throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(dc0VarM3424a.getClass())));
    }

    @Override // p000.m46
    /* JADX INFO: renamed from: f */
    public jf4 mo1601f(um5 um5Var) throws GeneralSecurityException {
        switch (this.f5320a) {
            case 13:
                ro5 ro5Var = (ro5) um5Var;
                xm5 xm5VarM10295o0 = u30.m10295o0(ro5Var.f14929e);
                f86 f86VarM4072t = g86.m4072t();
                l86 l86VarM7683w = n86.m7683w();
                q86 q86VarM9769v = s86.m9769v();
                int i = ro5Var.f14927c;
                q86VarM9769v.m6826e();
                ((s86) q86VarM9769v.f9243b).zze = i;
                s86 s86Var = (s86) q86VarM9769v.m6825d();
                l86VarM7683w.m6826e();
                n86.m7682v((n86) l86VarM7683w.f9243b, s86Var);
                int i2 = ro5Var.f14925a;
                l86VarM7683w.m6826e();
                ((n86) l86VarM7683w.f9243b).zzg = i2;
                n86 n86Var = (n86) l86VarM7683w.m6825d();
                f86VarM4072t.m6826e();
                g86.m4074v((g86) f86VarM4072t.f9243b, n86Var);
                zb6 zb6VarM1407y = bc6.m1407y();
                hc6 hc6VarM10309x0 = u30.m10309x0(ro5Var);
                zb6VarM1407y.m6826e();
                bc6.m1406w((bc6) zb6VarM1407y.f9243b, hc6VarM10309x0);
                int i3 = ro5Var.f14926b;
                zb6VarM1407y.m6826e();
                ((bc6) zb6VarM1407y.f9243b).zzg = i3;
                bc6 bc6Var = (bc6) zb6VarM1407y.m6825d();
                f86VarM4072t.m6826e();
                g86.m4075w((g86) f86VarM4072t.f9243b, bc6Var);
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", xm5VarM10295o0, ((g86) f86VarM4072t.m6825d()).m9842a());
            case 14:
                yo5 yo5Var = (yo5) um5Var;
                xm5 xm5VarM8093k0 = AbstractC2606oe.m8093k0(yo5Var.f19899d);
                y86 y86VarM11903x = z86.m11903x();
                c96 c96VarM8097m0 = AbstractC2606oe.m8097m0(yo5Var);
                y86VarM11903x.m6826e();
                z86.m11902w((z86) y86VarM11903x.f9243b, c96VarM8097m0);
                int i4 = yo5Var.f19896a;
                y86VarM11903x.m6826e();
                ((z86) y86VarM11903x.f9243b).zzg = i4;
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.AesEaxKey", xm5VarM8093k0, ((z86) y86VarM11903x.m6825d()).m9842a());
            case 24:
                cx5 cx5Var = (cx5) um5Var;
                xm5 xm5VarM5799b = ix5.m5799b(cx5Var.f3313d);
                qc6 qc6VarM9500v = rc6.m9500v();
                uc6 uc6VarM5802e = ix5.m5802e(cx5Var);
                qc6VarM9500v.m6826e();
                rc6.m9499u((rc6) qc6VarM9500v.f9243b, uc6VarM5802e);
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.HpkePrivateKey", xm5VarM5799b, ((rc6) qc6VarM9500v.m6825d()).m9842a());
            default:
                xw5 xw5Var = (xw5) um5Var;
                xm5 xm5VarM10536b = uy5.m10536b(xw5Var.f19254d);
                na6 na6VarM8019t = oa6.m8019t();
                ta6 ta6VarM10539e = uy5.m10539e(xw5Var);
                na6VarM8019t.m6826e();
                oa6.m8021v((oa6) na6VarM8019t.f9243b, ta6VarM10539e);
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", xm5VarM10536b, ((oa6) na6VarM8019t.m6825d()).m9842a());
        }
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f5320a) {
            case 0:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(90L, 55, "measurement.rb.attribution.client.min_time_after_boot_seconds").get()).longValue());
            case 1:
                List list2 = tq5.f16389a;
                zc5.f20439b.get();
                return (Boolean) bd5.f1463a.m1535K(31, "measurement.config.notify_trigger_uris_on_backgrounded", true).get();
            case 2:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(3600000L, 11, "45769094").get();
            case 3:
                List list4 = tq5.f16389a;
                return (Boolean) fe5.f4973c.get();
            case 4:
                List list5 = tq5.f16389a;
                return (Boolean) kg5.f9195a.get();
            case 5:
                List list6 = tq5.f16389a;
                return (Boolean) de5.f3615b.get();
            case 6:
                List list7 = tq5.f16389a;
                return (Boolean) xf5.f18931a.get();
            case 7:
                List list8 = tq5.f16389a;
                ze5.f20467b.get();
                return (Boolean) bf5.f1500a.m1535K(8, "measurement.rb.attribution.uuid_generation", true).get();
            case 8:
                List list9 = tq5.f16389a;
                return (Boolean) ef5.f4303a.get();
            case 9:
                List list10 = tq5.f16389a;
                return (Boolean) hf5.f6592b.get();
            case 10:
                List list11 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(10000L, 0, "measurement.ad_id_cache_time").get();
            default:
                return new Boolean(((Boolean) sf5.f15423a.get()).booleanValue());
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        switch (this.f5320a) {
            case 21:
                xp0 xp0Var = xp0.f19108v;
                w92 w92Var = ((a36) dc0Var).f67j;
                a36.m147D0(w92Var, xp0Var);
                xm5 xm5Var = (xm5) w92Var.f18168e;
                jd1.m6427e0(xm5Var);
                jd1.m6430h0(xm5Var, (Integer) w92Var.f18169f).m3329b();
                return new qw5();
            case 22:
            default:
                return mz5.m7605b((ex5) dc0Var);
            case 23:
                return qg6.m9215b((dx5) dc0Var);
        }
    }
}
