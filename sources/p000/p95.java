package p000;

import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f13266u;

    /* JADX INFO: renamed from: v */
    public String f13267v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p95(String str, int i) {
        super(1);
        this.f13266u = i;
        switch (i) {
            case 1:
                super(2);
                this.f13267v = str;
                break;
            case 2:
            default:
                lh0.m7226i(str, "refresh token cannot be null");
                this.f13267v = str;
                break;
            case 3:
                super(2);
                lh0.m7226i(str, "password cannot be null or empty");
                this.f13267v = str;
                break;
            case 4:
                super(2);
                lh0.m7226i(str, "email cannot be null or empty");
                this.f13267v = str;
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f13266u) {
            case 0:
                return "getAccessToken";
            case 1:
                return "signInAnonymously";
            case 2:
                return "unlinkFederatedCredential";
            case 3:
                return "updatePassword";
            default:
                return "updateEmail";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f13266u;
        m75 m75Var = this.f18862b;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String str = this.f13267v;
                ua5Var.getClass();
                lh0.m7225h(str);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(str);
                po5 po5Var = new po5(str);
                sb5 sb5Var = (sb5) m75Var2.f10401b;
                h75 h75Var = new h75(m75Var2, va5Var, 0);
                jb5 jb5Var = sb5Var.f15334c;
                AbstractC3062yw.m11769E(jb5Var.m1192e("/token", sb5Var.f15337f), po5Var, h75Var, new ue5(), (w92) jb5Var.f1023b);
                break;
            case 1:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String str2 = this.f13267v;
                ua5Var.getClass();
                lh0.m7228k(m75Var);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                zd5 zd5Var = new zd5();
                zd5Var.f20452d = str2;
                ((sb5) m75Var3.f10401b).m9806b(zd5Var, new r75(m75Var3, va5Var2, 2));
                break;
            case 2:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String str3 = this.f13267v;
                String strM10377j = ((i95) this.f18864d).f7078a.m10377j();
                ua5Var.getClass();
                lh0.m7225h(str3);
                lh0.m7225h(strM10377j);
                lh0.m7228k(m75Var);
                m75 m75Var4 = ua5Var.f16862a;
                va5 va5Var3 = new va5(m75Var, ua5.f16861c);
                m75Var4.getClass();
                lh0.m7225h(str3);
                lh0.m7225h(strM10377j);
                m75Var4.m7408r(strM10377j, new g85(m75Var4, str3, va5Var3, 0));
                break;
            case 3:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j2 = ((i95) this.f18864d).f7078a.m10377j();
                String str4 = this.f13267v;
                ua5Var.getClass();
                lh0.m7225h(strM10377j2);
                lh0.m7225h(str4);
                lh0.m7228k(m75Var);
                m75 m75Var5 = ua5Var.f16862a;
                va5 va5Var4 = new va5(m75Var, ua5.f16861c);
                m75Var5.getClass();
                lh0.m7225h(strM10377j2);
                lh0.m7225h(str4);
                m75Var5.m7408r(strM10377j2, new g85(m75Var5, str4, va5Var4, 1));
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j3 = ((i95) this.f18864d).f7078a.m10377j();
                String str5 = this.f13267v;
                ua5Var.getClass();
                lh0.m7225h(strM10377j3);
                lh0.m7225h(str5);
                lh0.m7228k(m75Var);
                m75 m75Var6 = ua5Var.f16862a;
                va5 va5Var5 = new va5(m75Var, ua5.f16861c);
                m75Var6.getClass();
                lh0.m7225h(strM10377j3);
                lh0.m7225h(str5);
                m75Var6.m7408r(strM10377j3, new g85(m75Var6, str5, va5Var5, 2));
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f13266u) {
            case 0:
                if (TextUtils.isEmpty(this.f18870j.f16939a)) {
                    ue5 ue5Var = this.f18870j;
                    String str = this.f13267v;
                    ue5Var.getClass();
                    lh0.m7225h(str);
                    ue5Var.f16939a = str;
                }
                ((fv5) this.f18865e).mo3967b(this.f18870j, this.f18864d);
                m11243i(qk5.m9291a(this.f18870j.f16940b));
                break;
            case 1:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                m11243i(new wc6(i95VarM6975C));
                break;
            case 2:
                i95 i95VarM6975C2 = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C2);
                m11243i(new wc6(i95VarM6975C2));
                break;
            case 3:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
            default:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p95(int i) {
        super(i);
        this.f13266u = 2;
    }
}
