package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f10425u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m95(int i, int i2) {
        super(i);
        this.f10425u = i2;
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f10425u) {
            case 0:
                return "delete";
            case 1:
                return "reload";
            default:
                return "unlinkEmailCredential";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f10425u;
        m75 m75Var = this.f18862b;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j = ((i95) this.f18864d).f7078a.m10377j();
                ua5Var.getClass();
                lh0.m7225h(strM10377j);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(strM10377j);
                m75Var2.m7408r(strM10377j, new o75(m75Var2, va5Var, 2));
                break;
            case 1:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j2 = ((i95) this.f18864d).f7078a.m10377j();
                ua5Var.getClass();
                lh0.m7225h(strM10377j2);
                lh0.m7228k(m75Var);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                lh0.m7225h(strM10377j2);
                m75Var3.m7408r(strM10377j2, new b85(m75Var3, va5Var2, 1));
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j3 = ((i95) this.f18864d).f7078a.m10377j();
                ua5Var.getClass();
                lh0.m7225h(strM10377j3);
                lh0.m7228k(m75Var);
                m75 m75Var4 = ua5Var.f16862a;
                va5 va5Var3 = new va5(m75Var, ua5.f16861c);
                m75Var4.getClass();
                lh0.m7225h(strM10377j3);
                m75Var4.m7408r(strM10377j3, new q75(m75Var4, va5Var3, 1));
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f10425u) {
            case 0:
                l76 l76Var = (l76) this.f18865e;
                FirebaseAuth firebaseAuth = l76Var.f9720b;
                m21 m21Var = firebaseAuth.f2660f;
                if (m21Var != null && ((i95) m21Var).f7079b.f8444a.equalsIgnoreCase(((i95) l76Var.f9719a).f7079b.f8444a)) {
                    firebaseAuth.m2234y();
                }
                m11243i(null);
                break;
            case 1:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
            default:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                m11243i(new wc6(i95VarM6975C));
                break;
        }
    }
}
