package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bo5 {

    /* JADX INFO: renamed from: a */
    public static final od6 f1654a = m1593a(16);

    /* JADX INFO: renamed from: b */
    public static final od6 f1655b = m1593a(32);

    /* JADX INFO: renamed from: c */
    public static final od6 f1656c;

    static {
        m1595c(16);
        m1595c(32);
        f1656c = m1594b(16, 16);
        m1594b(32, 32);
        md6 md6VarM8036t = od6.m8036t();
        v46 v46Var = op5.f12830a;
        md6VarM8036t.m7469g("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        md6VarM8036t.m7471i(2);
        md6 md6VarM8036t2 = od6.m8036t();
        v46 v46Var2 = tr5.f16465a;
        md6VarM8036t2.m7469g("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        md6VarM8036t2.m7471i(2);
    }

    /* JADX INFO: renamed from: a */
    public static od6 m1593a(int i) {
        h96 h96VarM4881x = i96.m4881x();
        h96VarM4881x.m6826e();
        ((i96) h96VarM4881x.f9243b).zze = i;
        i96 i96Var = (i96) h96VarM4881x.m6825d();
        md6 md6VarM8036t = od6.m8036t();
        md6VarM8036t.m7470h(i96Var.m9842a());
        v46 v46Var = cp5.f3200a;
        md6VarM8036t.m7469g("type.googleapis.com/google.crypto.tink.AesGcmKey");
        md6VarM8036t.m7471i(2);
        return (od6) md6VarM8036t.m6825d();
    }

    /* JADX INFO: renamed from: b */
    public static od6 m1594b(int i, int i2) {
        l86 l86VarM7683w = n86.m7683w();
        q86 q86VarM9769v = s86.m9769v();
        q86VarM9769v.m6826e();
        ((s86) q86VarM9769v.f9243b).zze = 16;
        s86 s86Var = (s86) q86VarM9769v.m6825d();
        l86VarM7683w.m6826e();
        n86.m7682v((n86) l86VarM7683w.f9243b, s86Var);
        l86VarM7683w.m6826e();
        ((n86) l86VarM7683w.f9243b).zzg = i;
        n86 n86Var = (n86) l86VarM7683w.m6825d();
        zb6 zb6VarM1407y = bc6.m1407y();
        fc6 fc6VarM4484x = hc6.m4484x();
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zze = wb6.SHA256.zza();
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zzf = i2;
        hc6 hc6Var = (hc6) fc6VarM4484x.m6825d();
        zb6VarM1407y.m6826e();
        bc6.m1406w((bc6) zb6VarM1407y.f9243b, hc6Var);
        zb6VarM1407y.m6826e();
        ((bc6) zb6VarM1407y.f9243b).zzg = 32;
        bc6 bc6Var = (bc6) zb6VarM1407y.m6825d();
        f86 f86VarM4072t = g86.m4072t();
        f86VarM4072t.m6826e();
        g86.m4074v((g86) f86VarM4072t.f9243b, n86Var);
        f86VarM4072t.m6826e();
        g86.m4075w((g86) f86VarM4072t.f9243b, bc6Var);
        g86 g86Var = (g86) f86VarM4072t.m6825d();
        md6 md6VarM8036t = od6.m8036t();
        md6VarM8036t.m7470h(g86Var.m9842a());
        v46 v46Var = lo5.f10115a;
        md6VarM8036t.m7469g("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        md6VarM8036t.m7471i(2);
        return (od6) md6VarM8036t.m6825d();
    }

    /* JADX INFO: renamed from: c */
    public static void m1595c(int i) {
        y86 y86VarM11903x = z86.m11903x();
        y86VarM11903x.m6826e();
        ((z86) y86VarM11903x.f9243b).zzg = i;
        b96 b96VarM1887v = c96.m1887v();
        b96VarM1887v.m6826e();
        ((c96) b96VarM1887v.f9243b).zze = 16;
        c96 c96Var = (c96) b96VarM1887v.m6825d();
        y86VarM11903x.m6826e();
        z86.m11902w((z86) y86VarM11903x.f9243b, c96Var);
        z86 z86Var = (z86) y86VarM11903x.m6825d();
        md6 md6VarM8036t = od6.m8036t();
        md6VarM8036t.m7470h(z86Var.m9842a());
        v46 v46Var = xo5.f19098a;
        md6VarM8036t.m7469g("type.googleapis.com/google.crypto.tink.AesEaxKey");
        md6VarM8036t.m7471i(2);
    }
}
