package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f15286u;

    /* JADX INFO: renamed from: v */
    public final wa3 f15287v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s95(wa3 wa3Var, int i) {
        super(2);
        this.f15286u = i;
        switch (i) {
            case 1:
                super(2);
                this.f15287v = wa3Var;
                break;
            default:
                lh0.m7229l(wa3Var, "credential cannot be null");
                this.f15287v = wa3Var;
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f15286u) {
            case 0:
                return "linkPhoneAuthCredential";
            default:
                return "updatePhoneNumber";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f15286u;
        m75 m75Var = this.f18862b;
        wa3 wa3Var = this.f15287v;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j = ((i95) this.f18864d).f7078a.m10377j();
                qg5 qg5VarM3006v0 = dc0.m3006v0(wa3Var);
                lh0.m7225h(strM10377j);
                ua5Var.getClass();
                lh0.m7228k(m75Var);
                lh0.m7225h(strM10377j);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(strM10377j);
                m75Var2.m7408r(strM10377j, new jf4(m75Var2, qg5VarM3006v0, va5Var));
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j2 = ((i95) this.f18864d).f7078a.m10377j();
                qg5 qg5VarM3006v1 = dc0.m3006v0(wa3Var);
                lh0.m7225h(strM10377j2);
                ua5Var.getClass();
                lh0.m7228k(m75Var);
                lh0.m7225h(strM10377j2);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                lh0.m7225h(strM10377j2);
                m75Var3.m7408r(strM10377j2, new jf4(m75Var3, qg5VarM3006v1, va5Var2));
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f15286u) {
            case 0:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                m11243i(new wc6(i95VarM6975C));
                break;
            default:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
        }
    }
}
