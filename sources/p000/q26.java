package p000;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q26 implements Continuation, p46, r26, i46 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13823a;

    public q26(rm5 rm5Var, int i) {
        this.f13823a = 5;
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) {
        k56 k56Var = (k56) dc0Var;
        r76 r76VarM9757x = s76.m9757x();
        w56 w56Var = k56Var.f8963j;
        y76 y76VarM11897v = z76.m11897v();
        int i = w56Var.f18073b;
        y76VarM11897v.m6826e();
        ((z76) y76VarM11897v.f9243b).zze = i;
        z76 z76Var = (z76) y76VarM11897v.m6825d();
        r76VarM9757x.m6826e();
        s76.m9756w((s76) r76VarM9757x.f9243b, z76Var);
        byte[] bArrM3329b = ((e75) k56Var.f8964k.f17465b).m3329b();
        ah5 ah5VarM11293e = xg5.m11293e(bArrM3329b, 0, bArrM3329b.length);
        r76VarM9757x.m6826e();
        s76.m9755v((s76) r76VarM9757x.f9243b, ah5VarM11293e);
        return w92.m10899i("type.googleapis.com/google.crypto.tink.AesCmacKey", ((s76) r76VarM9757x.m6825d()).m9842a(), zm5.f20635d, pd6.m8857b0(k56Var.f8963j.f18074c), k56Var.f8966m);
    }

    @Override // p000.i46
    /* JADX INFO: renamed from: c */
    public um5 mo1599c(jf4 jf4Var) throws GeneralSecurityException {
        String str = (String) jf4Var.f8404c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            C0522cg.m1952l(n32.m7632h("Wrong type URL in call to HmacProtoSerialization.parseParameters: ", str));
            return null;
        }
        try {
            bc6 bc6VarM1404u = bc6.m1404u((xg5) jf4Var.f8403b, hh5.f6619a);
            if (bc6VarM1404u.m1412x() != 0) {
                throw new GeneralSecurityException(n32.m7629e(bc6VarM1404u.m1412x(), "Parsing HmacParameters failed: unknown Version "));
            }
            lb4 lb4VarM2910b = d66.m2910b();
            lb4VarM2910b.f9770b = Integer.valueOf(bc6VarM1404u.m1411t());
            lb4VarM2910b.f9771c = Integer.valueOf(bc6VarM1404u.m1409A().m4486t());
            lb4VarM2910b.f9772d = (c66) w66.f18089a.m1531G(bc6VarM1404u.m1409A().m4487w());
            lb4VarM2910b.f9773e = w66.m10847a((xm5) jf4Var.f8405d);
            return lb4VarM2910b.m7131q();
        } catch (th5 e) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f13823a) {
            case 1:
                return (!task.isSuccessful() && (task.getException() instanceof n01) && ((n01) task.getException()).f10904a.equals("ERROR_INTERNAL_SUCCESS_SIGN_OUT")) ? Tasks.forResult(null) : task;
            default:
                if (task.isSuccessful()) {
                    return Tasks.forResult(null);
                }
                Exception exception = task.getException();
                String message = exception != null ? exception.getMessage() : "";
                return Tasks.forException(new n01("INTERNAL_ERROR", message != null ? message : ""));
        }
    }

    public /* synthetic */ q26(int i) {
        this.f13823a = i;
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) {
        return new v65((x56) dc0Var);
    }
}
