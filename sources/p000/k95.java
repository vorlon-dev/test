package p000;

import android.text.TextUtils;
import com.google.android.gms.internal.p012firebaseauthapi.C0535a;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k95 extends xb5 {

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f9040u;

    /* JADX INFO: renamed from: v */
    public final Object f9041v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(int i, String str, String str2, String str3) {
        super(4);
        this.f9040u = i;
        switch (i) {
            case 4:
                super(15);
                if (str2 != null) {
                    this.f9041v = new fd5(str3, str, str2);
                    return;
                } else {
                    C0522cg.m1954n("Null idToken");
                    throw null;
                }
            default:
                lh0.m7226i(str, "code cannot be null or empty");
                lh0.m7226i(str2, "new password cannot be null or empty");
                this.f9041v = new qd5(1, str, str2, str3);
                return;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f9040u) {
            case 0:
                return "confirmPasswordReset";
            case 1:
                return "getRecaptchaParam";
            case 2:
                return "getRecaptchaConfig";
            case 3:
                return "linkEmailAuthCredential";
            case 4:
                return "revokeAccessToken";
            case 5:
                return "signInWithCustomToken";
            case 6:
                return "startMfaEnrollment";
            case 7:
                return "updateProfile";
            default:
                return "verifyPhoneNumber";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f9040u;
        m75 m75Var = this.f18862b;
        Object obj = this.f9041v;
        int i2 = 19;
        switch (i) {
            case 0:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                qd5 qd5Var = (qd5) obj;
                ua5Var.getClass();
                lh0.m7228k(qd5Var);
                String str = qd5Var.f14103c;
                lh0.m7225h(str);
                lh0.m7228k(m75Var);
                m75 m75Var2 = ua5Var.f16862a;
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                m75Var2.getClass();
                lh0.m7225h(str);
                sb5 sb5Var = (sb5) m75Var2.f10401b;
                a85 a85Var = new a85(m75Var2, va5Var, 0);
                sb5Var.getClass();
                jb5 jb5Var = sb5Var.f15332a;
                AbstractC3062yw.m11769E(jb5Var.m1192e("/resetPassword", sb5Var.f15337f), qd5Var, a85Var, new ff5(), (w92) jb5Var.f1023b);
                break;
            case 1:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7228k((dl4) obj);
                m75 m75Var3 = ua5Var.f16862a;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                m75Var3.getClass();
                sb5 sb5Var2 = (sb5) m75Var3.f10401b;
                a85 a85Var2 = new a85(m75Var3, va5Var2, 1);
                sb5Var2.getClass();
                jb5 jb5Var2 = sb5Var2.f15332a;
                AbstractC3062yw.m11770F(jb5Var2.m1192e("/getRecaptchaParam", sb5Var2.f15337f), a85Var2, new pe5(), (w92) jb5Var2.f1023b);
                break;
            case 2:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                zm5 zm5Var = (zm5) obj;
                ua5Var.getClass();
                lh0.m7228k(zm5Var);
                m75 m75Var4 = ua5Var.f16862a;
                va5 va5Var3 = new va5(m75Var, ua5.f16861c);
                m75Var4.getClass();
                sb5 sb5Var3 = (sb5) m75Var4.f10401b;
                x75 x75Var = new x75(m75Var4, va5Var3, 1);
                sb5Var3.getClass();
                jb5 jb5Var3 = sb5Var3.f15333b;
                String strConcat = jb5Var3.m1192e("/recaptchaConfig", sb5Var3.f15337f).concat("&clientType=CLIENT_TYPE_ANDROID&version=RECAPTCHA_ENTERPRISE");
                String str2 = zm5Var.f20644b;
                if (!lh0.m7219T(str2)) {
                    strConcat = ba0.m1375n(strConcat, "&tenantId=", str2);
                }
                AbstractC3062yw.m11770F(strConcat, x75Var, new we5(), (w92) jb5Var3.f1023b);
                break;
            case 3:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                lq0 lq0Var = (lq0) obj;
                m21 m21Var = this.f18864d;
                lq0Var.getClass();
                lq0Var.f10134d = ((i95) m21Var).f7078a.m10377j();
                lq0Var.f10135e = true;
                ua5Var.m10353b(new rd5(lq0Var, null, null), m75Var);
                break;
            case 4:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                fd5 fd5Var = (fd5) obj;
                ua5Var.getClass();
                lh0.m7228k(fd5Var);
                m75 m75Var5 = ua5Var.f16862a;
                va5 va5Var4 = new va5(m75Var, ua5.f16861c);
                sb5 sb5Var4 = (sb5) m75Var5.f10401b;
                x75 x75Var2 = new x75(m75Var5, va5Var4, 2);
                sb5Var4.getClass();
                jb5 jb5Var4 = sb5Var4.f15333b;
                AbstractC3062yw.m11769E(jb5Var4.m1192e("/accounts:revokeToken", sb5Var4.f15337f), fd5Var, x75Var2, new kf5(), (w92) jb5Var4.f1023b);
                break;
            case 5:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                cm0 cm0Var = (cm0) obj;
                ua5Var.getClass();
                lh0.m7228k(cm0Var);
                lh0.m7228k(m75Var);
                m75 m75Var6 = ua5Var.f16862a;
                va5 va5Var5 = new va5(m75Var, ua5.f16861c);
                m75Var6.getClass();
                sb5 sb5Var5 = (sb5) m75Var6.f10401b;
                b85 b85Var = new b85(m75Var6, va5Var5, 0);
                sb5Var5.getClass();
                jb5 jb5Var5 = sb5Var5.f15332a;
                AbstractC3062yw.m11769E(jb5Var5.m1192e("/verifyCustomToken", sb5Var5.f15337f), cm0Var, b85Var, new ng5(), (w92) jb5Var5.f1023b);
                break;
            case 6:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                ua5Var.getClass();
                lh0.m7228k(m75Var);
                va5 va5Var6 = new va5(m75Var, ua5.f16861c);
                ua5Var.f16862a.m7413x((ig5) obj, va5Var6);
                break;
            case 7:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                String strM10377j = ((i95) this.f18864d).f7078a.m10377j();
                vp4 vp4Var = (vp4) obj;
                ua5Var.getClass();
                lh0.m7225h(strM10377j);
                lh0.m7228k(vp4Var);
                lh0.m7228k(m75Var);
                m75 m75Var7 = ua5Var.f16862a;
                va5 va5Var7 = new va5(m75Var, ua5.f16861c);
                m75Var7.getClass();
                lh0.m7225h(strM10377j);
                m75Var7.m7408r(strM10377j, new jf4(m75Var7, vp4Var, va5Var7));
                break;
            default:
                this.f18867g = new wx4(i2, this, taskCompletionSource);
                jf5 jf5Var = (jf5) obj;
                ua5Var.getClass();
                lh0.m7228k(m75Var);
                lh0.m7228k(jf5Var);
                String str3 = jf5Var.f8406a;
                va5 va5Var8 = new va5(m75Var, ua5.f16861c);
                C0535a c0535a = ua5Var.f16863b;
                if (c0535a.f2447c.get(str3) != null) {
                    if (!jf5Var.f8408c) {
                        c0535a.m2047f(va5Var8, str3);
                    } else {
                        c0535a.m2046e(str3);
                    }
                }
                long j = jf5Var.f8407b;
                boolean z = jf5Var.f8414x;
                if (ua5.m10351d(j, z)) {
                    jf5Var.f8415y = new qo5(c0535a.m2045c(), 7);
                }
                ua5Var.f16863b.m2044b(str3, va5Var8, j, z);
                m75 m75Var8 = ua5Var.f16862a;
                tc5 tc5Var = new tc5(c0535a, va5Var8, str3);
                m75Var8.getClass();
                lh0.m7225h(jf5Var.f8406a);
                sb5 sb5Var6 = (sb5) m75Var8.f10401b;
                kd1 kd1Var = new kd1(m75Var8, tc5Var);
                sb5Var6.getClass();
                String str4 = jf5Var.f8409d;
                if (!TextUtils.isEmpty(str4)) {
                    sb5Var6.m9809e().f18169f = str4;
                }
                jb5 jb5Var6 = sb5Var6.f15332a;
                AbstractC3062yw.m11769E(jb5Var6.m1192e("/sendVerificationCode", sb5Var6.f15337f), jf5Var, kd1Var, new nf5(), (w92) jb5Var6.f1023b);
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        switch (this.f9040u) {
            case 0:
                m11243i(null);
                break;
            case 1:
                m11243i(this.f18878r);
                break;
            case 2:
                m11243i(this.f18877q);
                break;
            case 3:
                i95 i95VarM6975C = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C);
                m11243i(new wc6(i95VarM6975C));
                break;
            case 4:
                m11243i(null);
                break;
            case 5:
                i95 i95VarM6975C2 = kx4.m6975C(this.f18863c, this.f18871k);
                ((fv5) this.f18865e).mo3967b(this.f18870j, i95VarM6975C2);
                m11243i(new wc6(i95VarM6975C2));
                break;
            case 6:
                m11243i(this.f18879s);
                break;
            case 7:
                ((fv5) this.f18865e).mo3967b(this.f18870j, kx4.m6975C(this.f18863c, this.f18871k));
                m11243i(null);
                break;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m6704j() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95() {
        super(11);
        this.f9040u = 1;
        this.f9041v = new dl4(7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(lq0 lq0Var) {
        super(2);
        this.f9040u = 3;
        lh0.m7229l(lq0Var, "credential cannot be null");
        this.f9041v = lq0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(vp4 vp4Var) {
        super(2);
        this.f9040u = 7;
        this.f9041v = vp4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(String str) {
        super(10);
        this.f9040u = 2;
        lh0.m7225h("RECAPTCHA_ENTERPRISE");
        this.f9041v = new zm5(str, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(String str, String str2) {
        super(2);
        this.f9040u = 5;
        lh0.m7226i(str, "token cannot be null or empty");
        cm0 cm0Var = new cm0();
        lh0.m7225h(str);
        cm0Var.f2356a = str;
        cm0Var.f2357b = str2;
        this.f9041v = cm0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(jf5 jf5Var) {
        super(8);
        this.f9040u = 8;
        this.f9041v = jf5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k95(pi5 pi5Var, String str) {
        super(12);
        this.f9040u = 6;
        String str2 = pi5Var.f13473a;
        lh0.m7225h(str2);
        this.f9041v = new ig5(str2, str);
    }
}
