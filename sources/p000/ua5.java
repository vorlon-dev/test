package p000;

import android.content.Context;
import com.google.android.gms.internal.p012firebaseauthapi.C0535a;
import com.google.firebase.C0618a;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ua5 {

    /* JADX INFO: renamed from: c */
    public static final zc2 f16861c = new zc2("FirebaseAuth", "FirebaseAuthFallback:");

    /* JADX INFO: renamed from: a */
    public final m75 f16862a;

    /* JADX INFO: renamed from: b */
    public final C0535a f16863b;

    public ua5(C0618a c0618a, ScheduledExecutorService scheduledExecutorService) {
        lh0.m7228k(c0618a);
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        lh0.m7228k(context);
        this.f16862a = new m75(new sb5(c0618a, xc2.m11248l()), 0);
        this.f16863b = new C0535a(context, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10351d(long j, boolean z) {
        if (j > 0 && z) {
            return true;
        }
        f16861c.m11954f("App hash will not be appended to the request.", new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m10352a(wa3 wa3Var, String str, ta5 ta5Var) {
        lh0.m7228k(ta5Var);
        lh0.m7228k(wa3Var);
        qg5 qg5VarM3006v0 = dc0.m3006v0(wa3Var);
        qg5VarM3006v0.f14147v = str;
        va5 va5Var = new va5(ta5Var, f16861c);
        m75 m75Var = this.f16862a;
        m75Var.getClass();
        sb5 sb5Var = (sb5) m75Var.f10401b;
        o75 o75Var = new o75(m75Var, va5Var, 1);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/verifyPhoneNumber", sb5Var.f15337f), qg5VarM3006v0, o75Var, new pg5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: b */
    public final void m10353b(rd5 rd5Var, ta5 ta5Var) {
        lh0.m7228k(ta5Var);
        lh0.m7228k(rd5Var.f14704c);
        lq0 lq0Var = rd5Var.f14704c;
        String str = rd5Var.f14706e;
        va5 va5Var = new va5(ta5Var, f16861c);
        m75 m75Var = this.f16862a;
        m75Var.getClass();
        lh0.m7228k(lq0Var);
        if (lq0Var.f10135e) {
            m75Var.m7408r(lq0Var.f10134d, new lb4(m75Var, lq0Var, str, va5Var));
        } else {
            m75Var.m7410u(new rd5(lq0Var, null, str), va5Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10354c(lg5 lg5Var, ta5 ta5Var) {
        lh0.m7228k(lg5Var);
        lh0.m7228k(ta5Var);
        va5 va5Var = new va5(ta5Var, f16861c);
        m75 m75Var = this.f16862a;
        m75Var.getClass();
        lg5Var.f9912D = true;
        sb5 sb5Var = (sb5) m75Var.f10401b;
        r75 r75Var = new r75(m75Var, va5Var, 1);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/verifyAssertion", sb5Var.f15337f), lg5Var, r75Var, new mg5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: e */
    public final void m10355e(String str, String str2, String str3, String str4, ta5 ta5Var) {
        lh0.m7225h(str);
        lh0.m7225h(str2);
        lh0.m7228k(ta5Var);
        va5 va5Var = new va5(ta5Var, f16861c);
        m75 m75Var = this.f16862a;
        m75Var.getClass();
        lh0.m7225h(str);
        lh0.m7225h(str2);
        C2635p c2635p = new C2635p();
        lh0.m7225h(str);
        c2635p.f13039b = str;
        lh0.m7225h(str2);
        c2635p.f13040c = str2;
        c2635p.f13041d = str3;
        c2635p.f13042e = str4;
        c2635p.f13038a = true;
        sb5 sb5Var = (sb5) m75Var.f10401b;
        o75 o75Var = new o75(m75Var, va5Var, 0);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/verifyPassword", sb5Var.f15337f), c2635p, o75Var, new og5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: f */
    public final void m10356f(String str, String str2, ta5 ta5Var) {
        lh0.m7225h(str);
        lh0.m7228k(ta5Var);
        va5 va5Var = new va5(ta5Var, f16861c);
        m75 m75Var = this.f16862a;
        m75Var.getClass();
        lh0.m7225h(str);
        qd5 qd5Var = new qd5(1, str, null, str2);
        sb5 sb5Var = (sb5) m75Var.f10401b;
        x75 x75Var = new x75(m75Var, va5Var, 0);
        sb5Var.getClass();
        jb5 jb5Var = sb5Var.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/resetPassword", sb5Var.f15337f), qd5Var, x75Var, new ff5(), (w92) jb5Var.f1023b);
    }
}
