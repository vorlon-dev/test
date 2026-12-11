package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f3533u;

    /* JADX INFO: renamed from: v */
    public final String f3534v;

    /* JADX INFO: renamed from: w */
    public final String f3535w;

    /* JADX INFO: renamed from: x */
    public final String f3536x;

    /* JADX INFO: renamed from: y */
    public final Object f3537y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d95(String str, String str2, String str3, String str4, int i) {
        super(2);
        this.f3533u = i;
        switch (i) {
            case 1:
                super(2);
                lh0.m7226i(str, "email cannot be null or empty");
                lh0.m7226i(str2, "password cannot be null or empty");
                this.f3534v = str;
                this.f3535w = str2;
                this.f3536x = str3;
                this.f3537y = str4;
                break;
            case 2:
                super(2);
                lh0.m7226i(str, "email cannot be null or empty");
                lh0.m7226i(str2, "password cannot be null or empty");
                this.f3534v = str;
                this.f3535w = str2;
                this.f3536x = str3;
                this.f3537y = str4;
                break;
            default:
                lh0.m7226i(str, "email cannot be null or empty");
                lh0.m7226i(str2, "password cannot be null or empty");
                this.f3534v = str;
                this.f3535w = str2;
                this.f3536x = str3;
                this.f3537y = str4;
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f3533u) {
            case 0:
                return "createUserWithEmailAndPassword";
            case 1:
                return "reauthenticateWithEmailPasswordWithData";
            case 2:
                return "signInWithEmailAndPassword";
            default:
                return "finalizeMfaEnrollment";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        zd5 zd5Var;
        int i = this.f3533u;
        m75 m75Var = this.f18862b;
        Object obj = this.f3537y;
        switch (i) {
            case 0:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.getClass();
                String str = this.f3534v;
                lh0.m7225h(str);
                String str2 = this.f3535w;
                lh0.m7225h(str2);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(str);
                lh0.m7225h(str2);
                ((sb5) m75Var2.f10401b).m9806b(new zd5(str, str2, this.f3536x, (String) obj, null, 2), new q75(m75Var2, va5Var, 0));
                break;
            case 1:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.m10355e(this.f3534v, this.f3535w, this.f3536x, (String) obj, this.f18862b);
                break;
            case 2:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.m10355e(this.f3534v, this.f3535w, this.f3536x, (String) obj, this.f18862b);
                break;
            default:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                zm2 zm2Var = (zm2) obj;
                ua5Var.getClass();
                lh0.m7228k(zm2Var);
                String str3 = this.f3534v;
                lh0.m7226i(str3, "cachedTokenState should not be empty.");
                lh0.m7228k(m75Var);
                boolean z = zm2Var instanceof ab3;
                String str4 = this.f3535w;
                String str5 = this.f3536x;
                if (z) {
                    wa3 wa3Var = ((ab3) zm2Var).f189a;
                    String str6 = wa3Var.f18181a;
                    lh0.m7228k(str6);
                    String str7 = wa3Var.f18182b;
                    lh0.m7228k(str7);
                    lh0.m7225h(str7);
                    lh0.m7225h(str6);
                    zd5Var = new zd5(str3, str6, str7, str4, str5, 0);
                } else if (!(zm2Var instanceof rj4)) {
                    C0522cg.m1952l("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
                } else {
                    rj4 rj4Var = (rj4) zm2Var;
                    jm5 jm5Var = rj4Var.f14828b;
                    lh0.m7228k(jm5Var);
                    lh0.m7225h(str4);
                    String str8 = jm5Var.f8573f;
                    lh0.m7225h(str8);
                    String str9 = rj4Var.f14827a;
                    lh0.m7225h(str9);
                    zd5Var = new zd5(str3, str4, str8, str9, str5, 1);
                }
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                m75Var3.m7408r(str3, new jf4(m75Var3, zd5Var, va5Var2));
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f3533u) {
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
            case 2:
                i95 i95VarM6975C3 = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C3);
                m11243i(new wc6(i95VarM6975C3));
                break;
            default:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d95(zm2 zm2Var, String str, String str2, String str3) {
        super(2);
        this.f3533u = 3;
        this.f3537y = zm2Var;
        lh0.m7225h(str);
        this.f3534v = str;
        this.f3535w = str2;
        this.f3536x = str3;
    }
}
