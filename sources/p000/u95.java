package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f16844u;

    /* JADX INFO: renamed from: v */
    public final lg5 f16845v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u95(AbstractC2744rg abstractC2744rg, String str, int i) {
        super(2);
        this.f16844u = i;
        switch (i) {
            case 2:
                super(2);
                lh0.m7229l(abstractC2744rg, "credential cannot be null");
                this.f16845v = pd6.m8855a0(abstractC2744rg, str);
                break;
            default:
                lh0.m7229l(abstractC2744rg, "credential cannot be null");
                lg5 lg5VarM8855a0 = pd6.m8855a0(abstractC2744rg, str);
                lg5VarM8855a0.f9923y = false;
                this.f16845v = lg5VarM8855a0;
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f16844u) {
            case 0:
                return "linkFederatedCredential";
            case 1:
                return "reauthenticateWithCredentialWithData";
            default:
                return "signInWithCredential";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f16844u;
        m75 m75Var = this.f18862b;
        lg5 lg5Var = this.f16845v;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j = ((i95) this.f18864d).f7078a.m10377j();
                ua5Var.getClass();
                lh0.m7225h(strM10377j);
                lh0.m7228k(lg5Var);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(strM10377j);
                m75Var2.m7408r(strM10377j, new jf4(m75Var2, lg5Var, va5Var));
                break;
            case 1:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.m10354c(lg5Var, m75Var);
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.m10354c(lg5Var, m75Var);
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f16844u) {
            case 0:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                m11243i(new wc6(i95VarM6975C));
                break;
            case 1:
                i95 i95VarM6975C2 = kx4.m6975C(this.f18863c, this.f18871k);
                if (!((i95) this.f18864d).f7079b.f8444a.equalsIgnoreCase(i95VarM6975C2.f7079b.f8444a)) {
                    m11240c(new Status(17024, null, null, null));
                } else {
                    ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C2);
                    m11243i(new wc6(i95VarM6975C2));
                }
                break;
            default:
                i95 i95VarM6975C3 = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C3);
                m11243i(new wc6(i95VarM6975C3));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u95(AbstractC2744rg abstractC2744rg) {
        super(2);
        this.f16844u = 0;
        lh0.m7229l(abstractC2744rg, "credential cannot be null");
        this.f16845v = pd6.m8855a0(abstractC2744rg, null);
    }
}
