package p000;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.UUID;
import javax.crypto.KeyAgreement;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p06 implements c56, p46, i46, m46, bh6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13053a;

    public p06(byte[] bArr, byte[] bArr2) {
        this.f13053a = 0;
    }

    /* JADX INFO: renamed from: a */
    public static xb6 m8716a(String str) {
        boolean z;
        nc6 nc6VarMo8027s;
        dc6 dc6Var = cc6.f2175e;
        lc6 lc6VarM3593c = fb6.m3593c();
        nc6 nc6Var = lc6VarM3593c.f9796b;
        if (nc6Var == ub6.f16881v) {
            nc6Var = null;
            fb6.m3592b(lc6VarM3593c, null);
            z = true;
        } else {
            z = false;
        }
        if (nc6Var == null) {
            UUID uuidM4472b = hb6.f6494c.m4472b();
            String strM8815b = pa6.m8815b(uuidM4472b);
            ow3 ow3Var = ob6.f11715v;
            xr1 xr1Var = (xr1) fb6.f4933a.get();
            if (!xr1Var.isEmpty()) {
                xr1Var.forEach(new nb6(1));
            }
            nc6VarMo8027s = new sb6(uuidM4472b, strM8815b, str, dc6Var, ow3Var, lc6VarM3593c);
        } else {
            nc6VarMo8027s = nc6Var instanceof wa6 ? ((wa6) nc6Var).mo8027s(str, dc6Var, false, lc6VarM3593c) : nc6Var.mo7722l(str, dc6Var, lc6VarM3593c);
        }
        fb6.m3592b(lc6VarM3593c, nc6VarMo8027s);
        return new xb6(nc6VarMo8027s, z);
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        switch (this.f13053a) {
            case 2:
                k56 k56Var = (k56) dc0Var;
                if (k56Var.f8963j.f18072a == 32) {
                    return new v65(k56Var);
                }
                nl5.m7797e("AesCmacKey size wrong, must be 32 bytes");
                return null;
            default:
                v66 v66Var = new v66();
                if (vc4.m10650c(2)) {
                    return v66Var;
                }
                nl5.m7797e("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                return null;
        }
    }

    @Override // p000.i46
    /* JADX INFO: renamed from: c */
    public um5 mo1599c(jf4 jf4Var) throws GeneralSecurityException {
        String str = (String) jf4Var.f8404c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            C0522cg.m1952l(n32.m7632h("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ", str));
            return null;
        }
        try {
            v76 v76VarM10608u = v76.m10608u((xg5) jf4Var.f8403b, hh5.f6619a);
            o36 o36VarM10841b = w56.m10841b();
            o36VarM10841b.m7955e(v76VarM10608u.m10612t());
            o36VarM10841b.m7956f(v76VarM10608u.m10613y().m11899t());
            o36VarM10841b.f11582c = pd6.m8859c0((xm5) jf4Var.f8405d);
            return o36VarM10841b.m7953c();
        } catch (th5 e) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
        }
    }

    @Override // p000.bh6
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object mo1496d(String str, Provider provider) {
        return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
    }

    @Override // p000.m46
    /* JADX INFO: renamed from: f */
    public jf4 mo1601f(um5 um5Var) {
        d66 d66Var = (d66) um5Var;
        xm5 xm5VarM10848b = w66.m10848b(d66Var.f3485c);
        zb6 zb6VarM1407y = bc6.m1407y();
        fc6 fc6VarM4484x = hc6.m4484x();
        int i = d66Var.f3484b;
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zzf = i;
        wb6 wb6Var = (wb6) w66.f18089a.m1530F(d66Var.f3486d);
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zze = wb6Var.zza();
        hc6 hc6Var = (hc6) fc6VarM4484x.m6825d();
        zb6VarM1407y.m6826e();
        bc6.m1406w((bc6) zb6VarM1407y.f9243b, hc6Var);
        int i2 = d66Var.f3483a;
        zb6VarM1407y.m6826e();
        ((bc6) zb6VarM1407y.f9243b).zzg = i2;
        return jf4.m6475o("type.googleapis.com/google.crypto.tink.HmacKey", xm5VarM10848b, ((bc6) zb6VarM1407y.m6825d()).m9842a());
    }

    public /* synthetic */ p06(int i) {
        this.f13053a = i;
    }
}
