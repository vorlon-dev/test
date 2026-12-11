package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ba5 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f1412u;

    /* JADX INFO: renamed from: v */
    public final wa3 f1413v;

    /* JADX INFO: renamed from: w */
    public final String f1414w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba5(wa3 wa3Var, String str, int i) {
        super(2);
        this.f1412u = i;
        switch (i) {
            case 1:
                super(2);
                this.f1413v = wa3Var;
                this.f1414w = str;
                break;
            default:
                wa3Var.f18184d = false;
                this.f1413v = wa3Var;
                this.f1414w = str;
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f1412u) {
            case 0:
                return "reauthenticateWithPhoneCredentialWithData";
            default:
                return "signInWithPhoneNumber";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f1412u;
        m75 m75Var = this.f18862b;
        String str = this.f1414w;
        wa3 wa3Var = this.f1413v;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.m10352a(wa3Var, str, m75Var);
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.m10352a(wa3Var, str, m75Var);
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f1412u) {
            case 0:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                if (!((i95) this.f18864d).f7079b.f8444a.equalsIgnoreCase(i95VarM6975C.f7079b.f8444a)) {
                    m11240c(new Status(17024, null, null, null));
                } else {
                    ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                    m11243i(new wc6(i95VarM6975C));
                }
                break;
            default:
                i95 i95VarM6975C2 = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C2);
                m11243i(new wc6(i95VarM6975C2));
                break;
        }
    }
}
