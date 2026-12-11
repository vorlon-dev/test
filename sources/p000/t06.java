package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t06 implements ia5, m46, r26 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15790a;

    public /* synthetic */ t06(int i) {
        this.f15790a = i;
    }

    @Override // p000.r26, p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) {
        x56 x56Var = (x56) dc0Var;
        tb6 tb6VarM10640y = vb6.m10640y();
        d66 d66Var = x56Var.f18729j;
        fc6 fc6VarM4484x = hc6.m4484x();
        int i = d66Var.f3484b;
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zzf = i;
        wb6 wb6Var = (wb6) w66.f18089a.m1530F(d66Var.f3486d);
        fc6VarM4484x.m6826e();
        ((hc6) fc6VarM4484x.f9243b).zze = wb6Var.zza();
        hc6 hc6Var = (hc6) fc6VarM4484x.m6825d();
        tb6VarM10640y.m6826e();
        vb6.m10639x((vb6) tb6VarM10640y.f9243b, hc6Var);
        byte[] bArrM3329b = ((e75) x56Var.f18730k.f17465b).m3329b();
        ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
        tb6VarM10640y.m6826e();
        vb6.m10638w((vb6) tb6VarM10640y.f9243b, ah5VarM11293e);
        return w92.m10899i("type.googleapis.com/google.crypto.tink.HmacKey", ((vb6) tb6VarM10640y.m6825d()).m9842a(), zm5.f20635d, w66.m10848b(x56Var.f18729j.f3485c), x56Var.f18732m);
    }

    @Override // p000.m46
    /* JADX INFO: renamed from: f */
    public jf4 mo1601f(um5 um5Var) throws GeneralSecurityException {
        switch (this.f15790a) {
            case 1:
                return ((h36) um5Var).f6337a;
            default:
                w56 w56Var = (w56) um5Var;
                xm5 xm5VarM8857b0 = pd6.m8857b0(w56Var.f18074c);
                u76 u76VarM10611x = v76.m10611x();
                y76 y76VarM11897v = z76.m11897v();
                int i = w56Var.f18073b;
                y76VarM11897v.m6826e();
                ((z76) y76VarM11897v.f9243b).zze = i;
                z76 z76Var = (z76) y76VarM11897v.m6825d();
                u76VarM10611x.m6826e();
                v76.m10610w((v76) u76VarM10611x.f9243b, z76Var);
                int i2 = w56Var.f18072a;
                u76VarM10611x.m6826e();
                ((v76) u76VarM10611x.f9243b).zzf = i2;
                return jf4.m6475o("type.googleapis.com/google.crypto.tink.AesCmacKey", xm5VarM8857b0, ((v76) u76VarM10611x.m6825d()).m9842a());
        }
    }
}
