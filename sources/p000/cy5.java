package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cy5 {

    /* JADX INFO: renamed from: a */
    public static final od6 f3327a;

    static {
        byte[] bArr = new byte[0];
        od6 od6Var = bo5.f1654a;
        ka6 ka6Var = ka6.UNCOMPRESSED;
        f3327a = m2832a(ka6Var, od6Var, 2, bArr);
        m2832a(ka6.COMPRESSED, od6Var, 4, bArr);
        m2832a(ka6Var, bo5.f1656c, 2, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static od6 m2832a(ka6 ka6Var, od6 od6Var, int i, byte[] bArr) {
        na6 na6VarM8019t = oa6.m8019t();
        eb6 eb6VarM4118t = gb6.m4118t();
        eb6VarM4118t.m6826e();
        ((gb6) eb6VarM4118t.f9243b).zze = mb6.NIST_P256.zza();
        eb6VarM4118t.m6826e();
        ((gb6) eb6VarM4118t.f9243b).zzf = wb6.SHA256.zza();
        ah5 ah5VarM11293e = xg5.m11293e(bArr, 0, bArr.length);
        eb6VarM4118t.m6826e();
        gb6.m4119u((gb6) eb6VarM4118t.f9243b, ah5VarM11293e);
        gb6 gb6Var = (gb6) eb6VarM4118t.m6825d();
        ha6 ha6VarM4888t = ia6.m4888t();
        ha6VarM4888t.m6826e();
        ia6.m4889u((ia6) ha6VarM4888t.f9243b, od6Var);
        ia6 ia6Var = (ia6) ha6VarM4888t.m6825d();
        ra6 ra6VarM10000y = ta6.m10000y();
        ra6VarM10000y.m6826e();
        ta6.m9999w((ta6) ra6VarM10000y.f9243b, gb6Var);
        ra6VarM10000y.m6826e();
        ta6.m9997u((ta6) ra6VarM10000y.f9243b, ia6Var);
        ra6VarM10000y.m6826e();
        ((ta6) ra6VarM10000y.f9243b).zzh = ka6Var.zza();
        ta6 ta6Var = (ta6) ra6VarM10000y.m6825d();
        na6VarM8019t.m6826e();
        oa6.m8021v((oa6) na6VarM8019t.f9243b, ta6Var);
        oa6 oa6Var = (oa6) na6VarM8019t.m6825d();
        md6 md6VarM8036t = od6.m8036t();
        v46 v46Var = rw5.f15057a;
        md6VarM8036t.m7469g("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        md6VarM8036t.m7471i(i);
        md6VarM8036t.m7470h(oa6Var.m9842a());
        return (od6) md6VarM8036t.m6825d();
    }
}
