package p000;

import android.text.TextUtils;
import com.google.android.gms.internal.p012firebaseauthapi.C0535a;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oa5 extends xb5 {

    /* JADX INFO: renamed from: A */
    public final String f11689A;

    /* JADX INFO: renamed from: B */
    public final String f11690B;

    /* JADX INFO: renamed from: C */
    public final boolean f11691C;

    /* JADX INFO: renamed from: D */
    public final Object f11692D;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f11693u = 1;

    /* JADX INFO: renamed from: v */
    public final String f11694v;

    /* JADX INFO: renamed from: w */
    public final String f11695w;

    /* JADX INFO: renamed from: x */
    public final long f11696x;

    /* JADX INFO: renamed from: y */
    public final boolean f11697y;

    /* JADX INFO: renamed from: z */
    public final String f11698z;

    public oa5(pi5 pi5Var, String str, String str2, long j, boolean z, String str3, String str4, String str5, boolean z2) {
        super(8);
        lh0.m7228k(pi5Var);
        lh0.m7225h(str);
        String str6 = pi5Var.f13473a;
        lh0.m7225h(str6);
        this.f11694v = str6;
        this.f11695w = str;
        this.f11698z = str2;
        this.f11696x = j;
        this.f11697y = z;
        this.f11689A = str3;
        this.f11690B = str4;
        this.f11692D = str5;
        this.f11691C = z2;
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: a */
    public final String mo1352a() {
        switch (this.f11693u) {
            case 0:
                return "startMfaEnrollment";
            default:
                return "startMfaSignInWithPhoneNumber";
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: d */
    public final void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var) {
        int i = this.f11693u;
        m75 m75Var = this.f18862b;
        boolean z = this.f11697y;
        Object obj = this.f11692D;
        switch (i) {
            case 0:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                String str = (String) obj;
                ua5Var.getClass();
                String str2 = this.f11694v;
                lh0.m7226i(str2, "idToken should not be empty.");
                lh0.m7228k(m75Var);
                va5 va5Var = new va5(m75Var, ua5.f16861c);
                C0535a c0535a = ua5Var.f16863b;
                HashMap map = c0535a.f2447c;
                String str3 = this.f11695w;
                if (map.get(str3) != null) {
                    if (!z) {
                        c0535a.m2047f(va5Var, str3);
                    } else {
                        c0535a.m2046e(str3);
                    }
                }
                lh0.m7225h(str3);
                eg5 eg5Var = new eg5(str2, str3, this.f11698z, this.f11689A, this.f11690B, str);
                long j = this.f11696x;
                boolean z2 = this.f11691C;
                if (ua5.m10351d(j, z2)) {
                    eg5Var.f4381v = new qo5(c0535a.m2045c(), 7);
                }
                ua5Var.f16863b.m2044b(str3, va5Var, j, z2);
                ua5Var.f16862a.m7413x(eg5Var, new tc5(c0535a, va5Var, str3));
                break;
            default:
                this.f18867g = new wx4(19, this, taskCompletionSource);
                bb3 bb3Var = (bb3) obj;
                ua5Var.getClass();
                lh0.m7228k(bb3Var);
                String str4 = this.f11694v;
                lh0.m7225h(str4);
                lh0.m7228k(m75Var);
                String str5 = bb3Var.f1431d;
                va5 va5Var2 = new va5(m75Var, ua5.f16861c);
                C0535a c0535a2 = ua5Var.f16863b;
                if (c0535a2.f2447c.get(str5) != null) {
                    if (!z) {
                        c0535a2.m2047f(va5Var2, str5);
                    } else {
                        c0535a2.m2046e(str5);
                    }
                }
                String str6 = bb3Var.f1428a;
                String str7 = bb3Var.f1431d;
                lh0.m7225h(str7);
                C2527ml c2527ml = new C2527ml(str4, str6, str7, this.f11695w, this.f11698z, this.f11689A, this.f11690B);
                long j2 = this.f11696x;
                boolean z3 = this.f11691C;
                if (ua5.m10351d(j2, z3)) {
                    c2527ml.f10679y = new qo5(c0535a2.m2045c(), 7);
                }
                ua5Var.f16863b.m2044b(str5, va5Var2, j2, z3);
                m75 m75Var2 = ua5Var.f16862a;
                tc5 tc5Var = new tc5(c0535a2, va5Var2, str5);
                m75Var2.getClass();
                sb5 sb5Var = (sb5) m75Var2.f10401b;
                f55 f55Var = new f55(m75Var2, tc5Var);
                sb5Var.getClass();
                String str8 = (String) c2527ml.f10675f;
                if (!TextUtils.isEmpty(str8)) {
                    sb5Var.m9809e().f18169f = str8;
                }
                jb5 jb5Var = sb5Var.f15333b;
                AbstractC3062yw.m11769E(jb5Var.m1192e("/accounts/mfaSignIn:start", sb5Var.f15337f), c2527ml, f55Var, new wf5(), (w92) jb5Var.f1023b);
                break;
        }
    }

    @Override // p000.xb5
    /* JADX INFO: renamed from: h */
    public final void mo1354h() {
        int i = this.f11693u;
    }

    /* JADX INFO: renamed from: j */
    private final void m8017j() {
    }

    /* JADX INFO: renamed from: k */
    private final void m8018k() {
    }

    public oa5(bb3 bb3Var, String str, String str2, long j, boolean z, String str3, String str4, String str5, boolean z2) {
        super(8);
        lh0.m7228k(bb3Var);
        this.f11692D = bb3Var;
        lh0.m7225h(str);
        this.f11694v = str;
        this.f11695w = str2;
        this.f11696x = j;
        this.f11697y = z;
        this.f11698z = str3;
        this.f11689A = str4;
        this.f11690B = str5;
        this.f11691C = z2;
    }
}
