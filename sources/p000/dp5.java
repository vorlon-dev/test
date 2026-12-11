package p000;

import android.content.Context;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dp5 implements al5, i46, p46, m46, r26, a56, Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3852a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ dp5 f3842b = new dp5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ dp5 f3843c = new dp5(1);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ dp5 f3844d = new dp5(2);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ dp5 f3845e = new dp5(3);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ dp5 f3846f = new dp5(4);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ dp5 f3847v = new dp5(5);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ dp5 f3848w = new dp5(6);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ dp5 f3849x = new dp5(7);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ dp5 f3850y = new dp5(8);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ dp5 f3851z = new dp5(9);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ dp5 f3840A = new dp5(10);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ dp5 f3841B = new dp5(11);

    public /* synthetic */ dp5(int i) {
        this.f3852a = i;
    }

    /* JADX INFO: renamed from: a */
    public sp0 m3144a(Context context, String str, rp0 rp0Var) {
        int iMo1597a;
        int i = 0;
        switch (this.f3852a) {
            case 15:
                sp0 sp0Var = new sp0();
                int iMo1602g = rp0Var.mo1602g(context, str);
                sp0Var.f15623a = iMo1602g;
                if (iMo1602g != 0) {
                    sp0Var.f15625c = -1;
                } else {
                    int iMo1597a2 = rp0Var.mo1597a(context, str, true);
                    sp0Var.f15624b = iMo1597a2;
                    if (iMo1597a2 != 0) {
                        sp0Var.f15625c = 1;
                    }
                }
                return sp0Var;
            case 21:
                sp0 sp0Var2 = new sp0();
                sp0Var2.f15623a = rp0Var.mo1602g(context, str);
                int iMo1597a3 = rp0Var.mo1597a(context, str, true);
                sp0Var2.f15624b = iMo1597a3;
                int i2 = sp0Var2.f15623a;
                if (i2 == 0) {
                    if (iMo1597a3 != 0) {
                    }
                    sp0Var2.f15625c = i;
                    return sp0Var2;
                }
                i = i2;
                i = i >= iMo1597a3 ? -1 : 1;
                sp0Var2.f15625c = i;
                return sp0Var2;
            default:
                sp0 sp0Var3 = new sp0();
                int iMo1602g2 = rp0Var.mo1602g(context, str);
                sp0Var3.f15623a = iMo1602g2;
                if (iMo1602g2 != 0) {
                    iMo1597a = rp0Var.mo1597a(context, str, false);
                    sp0Var3.f15624b = iMo1597a;
                } else {
                    iMo1597a = rp0Var.mo1597a(context, str, true);
                    sp0Var3.f15624b = iMo1597a;
                }
                int i3 = sp0Var3.f15623a;
                if (i3 == 0) {
                    if (iMo1597a != 0) {
                    }
                    sp0Var3.f15625c = i;
                    return sp0Var3;
                }
                i = i3;
                i = i >= iMo1597a ? -1 : 1;
                sp0Var3.f15625c = i;
                return sp0Var3;
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) {
        switch (this.f3852a) {
            case 17:
                hp5 hp5Var = (hp5) dc0Var;
                k96 k96VarM7430w = m96.m7430w();
                byte[] bArrM3329b = ((e75) hp5Var.f6743k.f17465b).m3329b();
                ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
                k96VarM7430w.m6826e();
                m96.m7429v((m96) k96VarM7430w.f9243b, ah5VarM11293e);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((m96) k96VarM7430w.m6825d()).m9842a(), zm5.f20635d, lh0.m7217R(hp5Var.f6742j.f10732b), hp5Var.f6745m);
            default:
                np5 np5Var = (np5) dc0Var;
                ba6 ba6VarM1898w = ca6.m1898w();
                byte[] bArrM3329b2 = ((e75) np5Var.f11299k.f17465b).m3329b();
                ah5 ah5VarM11293e2 = xg5.m11293e(bArrM3329b2, 0, bArrM3329b2.length);
                ba6VarM1898w.m6826e();
                ca6.m1897v((ca6) ba6VarM1898w.f9243b, ah5VarM11293e2);
                return w92.m10899i("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((ca6) ba6VarM1898w.m6825d()).m9842a(), zm5.f20635d, jd1.m6436k0(np5Var.f11298j.f13584a), np5Var.f11301m);
        }
    }

    @Override // p000.i46
    /* JADX INFO: renamed from: c */
    public um5 mo1599c(jf4 jf4Var) throws GeneralSecurityException {
        switch (this.f3852a) {
            case 12:
                String str = (String) jf4Var.f8404c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ", str));
                    return null;
                }
                try {
                    return g36.m4038y(bf6.m1445u((xg5) jf4Var.f8403b, hh5.f6619a), (xm5) jf4Var.f8405d);
                } catch (th5 e) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
                }
            case 14:
                String str2 = (String) jf4Var.f8404c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ", str2));
                    return null;
                }
                try {
                    g86 g86VarM4073u = g86.m4073u((xg5) jf4Var.f8403b, hh5.f6619a);
                    if (g86VarM4073u.m4077y().m1412x() != 0) {
                        nl5.m7797e("Only version 0 keys are accepted");
                        return null;
                    }
                    C0017ab c0017abM9626b = ro5.m9626b();
                    c0017abM9626b.m297l(g86VarM4073u.m4076x().m7685t());
                    c0017abM9626b.m300p(g86VarM4073u.m4077y().m1411t());
                    c0017abM9626b.m304t(g86VarM4073u.m4076x().m7686y().m9771t());
                    c0017abM9626b.m307w(g86VarM4073u.m4077y().m1409A().m4486t());
                    c0017abM9626b.f183e = u30.m10300r0(g86VarM4073u.m4077y().m1409A().m4487w());
                    c0017abM9626b.f184f = u30.m10297p0((xm5) jf4Var.f8405d);
                    return c0017abM9626b.m295j();
                } catch (th5 e2) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e2);
                }
            case 25:
                String str3 = (String) jf4Var.f8404c;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ", str3));
                    return null;
                }
                try {
                    return ix5.m5800c((xm5) jf4Var.f8405d, rc6.m9498t((xg5) jf4Var.f8403b, hh5.f6619a).m9501w());
                } catch (th5 e3) {
                    throw new GeneralSecurityException("Parsing HpkeParameters failed: ", e3);
                }
            default:
                String str4 = (String) jf4Var.f8404c;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
                    C0522cg.m1952l(n32.m7632h("Wrong type URL in call to EciesProtoSerialization.parseParameters: ", str4));
                    return null;
                }
                try {
                    return uy5.m10537c((xm5) jf4Var.f8405d, oa6.m8020u((xg5) jf4Var.f8403b, hh5.f6619a).m8022w());
                } catch (th5 e4) {
                    throw new GeneralSecurityException("Parsing EciesParameters failed: ", e4);
                }
        }
    }

    @Override // p000.a56
    /* JADX INFO: renamed from: e */
    public Object mo175e(em5 em5Var) throws GeneralSecurityException {
        dc0 dc0VarM3424a = em5Var.m3424a();
        if (dc0VarM3424a instanceof dx5) {
            return qg6.m9215b((dx5) dc0VarM3424a);
        }
        if (dc0VarM3424a instanceof nx5) {
            return jz5.m6647a((nx5) dc0VarM3424a);
        }
        throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(dc0VarM3424a.getClass())));
    }

    @Override // p000.m46
    /* JADX INFO: renamed from: f */
    public jf4 mo1601f(um5 um5Var) throws GeneralSecurityException {
        switch (this.f3852a) {
            case 16:
                gp5 gp5Var = (gp5) um5Var;
                dc0.m2963C0(gp5Var);
                xm5 xm5VarM3007x0 = dc0.m3007x0(gp5Var.f6066d);
                h96 h96VarM4881x = i96.m4881x();
                int i = gp5Var.f6063a;
                h96VarM4881x.m6826e();
                ((i96) h96VarM4881x.f9243b).zze = i;
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.AesGcmKey", xm5VarM3007x0, ((i96) h96VarM4881x.m6825d()).m9842a());
            case 19:
                lr5 lr5Var = (lr5) um5Var;
                xm5 xm5VarM9965I = t93.m9965I(lr5Var.f10151a);
                lf6 lf6VarM7729w = nf6.m7729w();
                qf6 qf6VarM9833v = sf6.m9833v();
                int i2 = lr5Var.f10152b;
                qf6VarM9833v.m6826e();
                ((sf6) qf6VarM9833v.f9243b).zze = i2;
                sf6 sf6Var = (sf6) qf6VarM9833v.m6825d();
                lf6VarM7729w.m6826e();
                nf6.m7728v((nf6) lf6VarM7729w.f9243b, sf6Var);
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.XAesGcmKey", xm5VarM9965I, ((nf6) lf6VarM7729w.m6825d()).m9842a());
            default:
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", yk3.m11657t(((wr5) um5Var).f18516a), bg6.m1462v().m9842a());
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        aa5 aa5VarM11222e;
        ov5 ov5Var = (ov5) task.getResult();
        fz5 fz5VarM5813z = iz5.m5813z();
        String str = ov5Var.f12957a;
        fz5VarM5813z.m11220c();
        ((iz5) fz5VarM5813z.f18811b).m5814A(str);
        String str2 = ov5Var.f12959c;
        fz5VarM5813z.m11220c();
        ((iz5) fz5VarM5813z.f18811b).m5816C(str2);
        boolean z = ov5Var.f12962f;
        fz5VarM5813z.m11220c();
        ((iz5) fz5VarM5813z.f18811b).m5819F(z);
        long j = ov5Var.f12963v;
        fz5VarM5813z.m11220c();
        ((iz5) fz5VarM5813z.f18811b).m5820G(j);
        byte[] bArr = ov5Var.f12958b;
        if (bArr != null) {
            u85 u85VarM10618h = v85.m10618h(bArr, 0, bArr.length);
            fz5VarM5813z.m11220c();
            ((iz5) fz5VarM5813z.f18811b).m5815B(u85VarM10618h);
        }
        for (mv5 mv5Var : ov5Var.f12960d) {
            for (xv5 xv5Var : mv5Var.f10838b) {
                int i = xv5Var.f19232v;
                String str3 = xv5Var.f19226a;
                if (i == 1) {
                    kz5 kz5VarM7922z = nz5.m7922z();
                    kz5VarM7922z.m7013h(str3);
                    if (i != 1) {
                        C0522cg.m1952l("Not a long type");
                        return null;
                    }
                    long j2 = xv5Var.f19227b;
                    kz5VarM7922z.m11220c();
                    ((nz5) kz5VarM7922z.f18811b).m7924C(j2);
                    aa5VarM11222e = kz5VarM7922z.m11222e();
                } else if (i == 2) {
                    kz5 kz5VarM7922z2 = nz5.m7922z();
                    kz5VarM7922z2.m7013h(str3);
                    if (i != 2) {
                        C0522cg.m1952l("Not a boolean type");
                        return null;
                    }
                    boolean z2 = xv5Var.f19228c;
                    kz5VarM7922z2.m11220c();
                    ((nz5) kz5VarM7922z2.f18811b).m7925D(z2);
                    aa5VarM11222e = kz5VarM7922z2.m11222e();
                } else if (i == 3) {
                    kz5 kz5VarM7922z3 = nz5.m7922z();
                    kz5VarM7922z3.m7013h(str3);
                    if (i != 3) {
                        C0522cg.m1952l("Not a double type");
                        return null;
                    }
                    double d = xv5Var.f19229d;
                    kz5VarM7922z3.m11220c();
                    ((nz5) kz5VarM7922z3.f18811b).m7926E(d);
                    aa5VarM11222e = kz5VarM7922z3.m11222e();
                } else if (i == 4) {
                    kz5 kz5VarM7922z4 = nz5.m7922z();
                    kz5VarM7922z4.m7013h(str3);
                    if (i != 4) {
                        C0522cg.m1952l("Not a String type");
                        return null;
                    }
                    String str4 = xv5Var.f19230e;
                    lh0.m7228k(str4);
                    kz5VarM7922z4.m11220c();
                    ((nz5) kz5VarM7922z4.f18811b).m7927F(str4);
                    aa5VarM11222e = kz5VarM7922z4.m11222e();
                } else {
                    if (i != 5) {
                        C0522cg.m1952l(vc4.m10663p(i, "Unrecognized flag type: ", new StringBuilder(String.valueOf(i).length() + 24)));
                        return null;
                    }
                    kz5 kz5VarM7922z5 = nz5.m7922z();
                    kz5VarM7922z5.m7013h(str3);
                    if (i != 5) {
                        C0522cg.m1952l("Not a bytes type");
                        return null;
                    }
                    byte[] bArr2 = xv5Var.f19231f;
                    lh0.m7228k(bArr2);
                    u85 u85VarM10618h2 = v85.m10618h(bArr2, 0, bArr2.length);
                    kz5VarM7922z5.m11220c();
                    ((nz5) kz5VarM7922z5.f18811b).m7928G(u85VarM10618h2);
                    aa5VarM11222e = kz5VarM7922z5.m11222e();
                }
                fz5VarM5813z.m11220c();
                ((iz5) fz5VarM5813z.f18811b).m5817D((nz5) aa5VarM11222e);
            }
            String[] strArr = mv5Var.f10839c;
            if (strArr != null) {
                for (String str5 : strArr) {
                    fz5VarM5813z.m11220c();
                    ((iz5) fz5VarM5813z.f18811b).m5818E(str5);
                }
            }
        }
        return (iz5) fz5VarM5813z.m11222e();
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f3852a) {
            case 0:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(864000000L, 57, "measurement.rb.attribution.max_queue_time").get();
            case 1:
                List list2 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(1000L, 24, "measurement.rb.max_trigger_registrations_per_day").get()).longValue());
            case 2:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return (Boolean) bd5.f1463a.m1535K(10, "measurement.config.default_flag_values", true).get();
            case 3:
                List list4 = tq5.f16389a;
                return (Boolean) fe5.f4972b.get();
            case 4:
                List list5 = tq5.f16389a;
                return (Boolean) qe5.f14119a.get();
            case 5:
                List list6 = tq5.f16389a;
                return Integer.valueOf((int) ((Long) ed5.f4263a.get()).longValue());
            case 6:
                List list7 = tq5.f16389a;
                return (Boolean) of5.f11793a.get();
            case 7:
                List list8 = tq5.f16389a;
                ze5.f20467b.get();
                return (Boolean) bf5.f1500a.m1535K(6, "measurement.rb.attribution.service", true).get();
            case 8:
                List list9 = tq5.f16389a;
                ze5.f20467b.get();
                return (Boolean) bf5.f1500a.m1535K(4, "measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true).get();
            case 9:
                List list10 = tq5.f16389a;
                ze5.f20467b.get();
                return (Boolean) bf5.f1500a.m1535K(2, "measurement.rb.attribution.service.trigger_uris_high_priority", true).get();
            case 10:
                List list11 = tq5.f16389a;
                return (Boolean) hf5.f6591a.get();
            default:
                return new Boolean(((Boolean) ne5.f11120a.get()).booleanValue());
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) {
        switch (this.f3852a) {
            case 13:
                return tu5.m10155c((fr5) dc0Var);
            default:
                xp0 xp0Var = xp0.f19108v;
                w92 w92Var = ((a36) dc0Var).f67j;
                a36.m147D0(w92Var, xp0Var);
                jd1.m6430h0((xm5) w92Var.f18168e, (Integer) w92Var.f18169f).m3329b();
                return new jz5();
        }
    }
}
