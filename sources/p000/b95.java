package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f1397u;

    /* JADX INFO: renamed from: v */
    public final String f1398v;

    /* JADX INFO: renamed from: w */
    public final String f1399w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b95(String str, String str2, int i) {
        super(4);
        this.f1397u = i;
        switch (i) {
            case 1:
                super(7);
                lh0.m7226i(str, "code cannot be null or empty");
                this.f1398v = str;
                this.f1399w = str2;
                break;
            case 2:
                super(3);
                lh0.m7226i(str, "email cannot be null or empty");
                this.f1398v = str;
                this.f1399w = str2;
                break;
            case 3:
                super(4);
                lh0.m7226i(str, "code cannot be null or empty");
                this.f1398v = str;
                this.f1399w = str2;
                break;
            default:
                lh0.m7226i(str, "code cannot be null or empty");
                this.f1398v = str;
                this.f1399w = str2;
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f1397u) {
            case 0:
                return "checkActionCode";
            case 1:
                return "applyActionCode";
            case 2:
                return "fetchSignInMethodsForEmail";
            default:
                return "verifyPasswordResetCode";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f1397u;
        m75 m75Var = this.f18862b;
        String str = this.f1399w;
        String str2 = this.f1398v;
        switch (i) {
            case 0:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.m10356f(str2, str, m75Var);
                break;
            case 1:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7225h(str2);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(str2);
                C2527ml c2527ml = new C2527ml();
                lh0.m7225h(str2);
                c2527ml.f10672c = str2;
                c2527ml.f10679y = str;
                sb5 sb5Var = (sb5) m75Var2.f10401b;
                a85 a85Var = new a85(m75Var2, va5Var, 2);
                jb5 jb5Var = sb5Var.f15332a;
                AbstractC3062yw.m11769E(jb5Var.m1192e("/setAccountInfo", sb5Var.f15337f), c2527ml, a85Var, new pf5(), (w92) jb5Var.f1023b);
                break;
            case 2:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7225h(str2);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                lh0.m7225h(str2);
                qd5 qd5Var = new qd5(str2, str);
                sb5 sb5Var2 = (sb5) m75Var3.f10401b;
                v75 v75Var = new v75(m75Var3, va5Var2, 0);
                sb5Var2.getClass();
                jb5 jb5Var2 = sb5Var2.f15332a;
                String strM1192e = jb5Var2.m1192e("/createAuthUri", sb5Var2.f15337f);
                od5 od5Var = new od5();
                new ArrayList();
                AbstractC3062yw.m11769E(strM1192e, qd5Var, v75Var, od5Var, (w92) jb5Var2.f1023b);
                break;
            default:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                ua5Var.m10356f(str2, str, m75Var);
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f1397u) {
            case 0:
                m11243i(new kb6(this.f18873m));
                break;
            case 1:
                m11243i(null);
                break;
            case 2:
                List list = this.f18872l.f11757a;
                if (list == null) {
                    zf5 zf5Var = id5.f7147d;
                    list = dj5.f3742v;
                }
                m11243i(new yi5(list));
                break;
            default:
                ff5 ff5Var = this.f18873m;
                ff5Var.getClass();
                String str = ff5Var.f4984c;
                char c = 3;
                if (str != null) {
                    char c2 = 5;
                    switch (str) {
                        case "REVERT_SECOND_FACTOR_ADDITION":
                            c2 = 6;
                            break;
                        case "PASSWORD_RESET":
                            c2 = 0;
                            break;
                        case "VERIFY_EMAIL":
                            c2 = 1;
                            break;
                        case "VERIFY_AND_CHANGE_EMAIL":
                            break;
                        case "EMAIL_SIGNIN":
                            c2 = 4;
                            break;
                        case "RECOVER_EMAIL":
                            c2 = 2;
                            break;
                        default:
                            c2 = 3;
                            break;
                    }
                    if (c2 != 4 && c2 != 3) {
                        cf5 cf5Var = ff5Var.f4985d;
                        if (cf5Var != null) {
                            String str2 = ff5Var.f4982a;
                            an2 an2VarM8085g0 = AbstractC2606oe.m8085g0(cf5Var);
                            lh0.m7225h(str2);
                            lh0.m7228k(an2VarM8085g0);
                        } else {
                            String str3 = ff5Var.f4983b;
                            String str4 = ff5Var.f4982a;
                            if (str3 != null) {
                                lh0.m7225h(str3);
                                lh0.m7225h(str4);
                            } else if (str4 != null) {
                                lh0.m7225h(str4);
                            }
                        }
                    }
                    c = c2;
                }
                if (c == 0) {
                    m11243i(this.f18873m.f4982a);
                } else {
                    m11240c(new Status(17499, null, null, null));
                }
                break;
        }
    }
}
