package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f11045u = 1;

    /* JADX INFO: renamed from: v */
    public final String f11046v;

    /* JADX INFO: renamed from: w */
    public final String f11047w;

    /* JADX INFO: renamed from: x */
    public final Object f11048x;

    public n95(String str, String str2, String str3) {
        super(2);
        lh0.m7225h(str);
        this.f11046v = str;
        lh0.m7225h(str2);
        this.f11047w = str2;
        this.f11048x = str3;
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f11045u) {
            case 0:
                return "finalizeMfaSignIn";
            default:
                return "unenrollMfa";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f11045u;
        m75 m75Var = this.f18862b;
        Object obj = this.f11048x;
        String str = this.f11047w;
        String str2 = this.f11046v;
        switch (i) {
            case 0:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                zm2 zm2Var = (zm2) obj;
                zc2 zc2Var = ua5.f16861c;
                m75 m75Var2 = ua5Var.f16862a;
                lh0.m7225h(str2);
                lh0.m7228k(zm2Var);
                lh0.m7228k(m75Var);
                if (zm2Var instanceof ab3) {
                    wa3 wa3Var = ((ab3) zm2Var).f189a;
                    String str3 = wa3Var.f18181a;
                    lh0.m7228k(str3);
                    String str4 = wa3Var.f18182b;
                    lh0.m7228k(str4);
                    lh0.m7225h(str4);
                    lh0.m7225h(str3);
                    m75Var2.m7411v(new lb4(str2, str3, str4, str), new va5(m75Var, zc2Var));
                } else if (!(zm2Var instanceof rj4)) {
                    C0522cg.m1952l("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
                } else {
                    rj4 rj4Var = (rj4) zm2Var;
                    String str5 = rj4Var.f14827a;
                    lh0.m7225h(str5);
                    String str6 = rj4Var.f14829c;
                    lh0.m7225h(str6);
                    lh0.m7225h(str5);
                    lh0.m7225h(str6);
                    by3 by3Var = new by3();
                    lh0.m7225h("totp");
                    lh0.m7225h(str2);
                    by3Var.f1863a = str2;
                    by3Var.f1864b = str5;
                    by3Var.f1865c = str;
                    by3Var.f1866d = str6;
                    m75Var2.m7411v(by3Var, new va5(m75Var, zc2Var));
                }
                break;
            default:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7226i(str2, "cachedTokenState should not be empty.");
                lh0.m7226i(str, "uid should not be empty.");
                lh0.m7228k(m75Var);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                lh0.m7225h(str2);
                lh0.m7225h(str);
                by3 by3Var2 = new by3();
                by3Var2.f1863a = str;
                by3Var2.f1864b = (String) obj;
                by3Var2.f1865c = va5Var;
                Objects.requireNonNull(m75Var3);
                by3Var2.f1866d = m75Var3;
                m75Var3.m7408r(str2, by3Var2);
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f11045u) {
            case 0:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                m21 m21Var = this.f18864d;
                if (m21Var == null || ((i95) m21Var).f7079b.f8444a.equalsIgnoreCase(i95VarM6975C.f7079b.f8444a)) {
                    ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                    m11243i(new wc6(i95VarM6975C));
                } else {
                    m11240c(new Status(17024, null, null, null));
                }
                break;
            default:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
        }
    }

    public n95(zm2 zm2Var, String str, String str2) {
        super(2);
        this.f11048x = zm2Var;
        lh0.m7225h(str);
        this.f11046v = str;
        this.f11047w = str2;
    }
}
