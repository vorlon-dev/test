package p000;

import android.text.TextUtils;
import com.google.firebase.C0618a;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sb5 {

    /* JADX INFO: renamed from: a */
    public jb5 f15332a;

    /* JADX INFO: renamed from: b */
    public jb5 f15333b;

    /* JADX INFO: renamed from: c */
    public jb5 f15334c;

    /* JADX INFO: renamed from: d */
    public final xc2 f15335d;

    /* JADX INFO: renamed from: e */
    public final C0618a f15336e;

    /* JADX INFO: renamed from: f */
    public final String f15337f;

    /* JADX INFO: renamed from: g */
    public w92 f15338g;

    public sb5(C0618a c0618a, xc2 xc2Var) {
        this.f15336e = c0618a;
        c0618a.m2200a();
        String str = c0618a.f2643c.f18660a;
        this.f15337f = str;
        c0618a.m2200a();
        c0618a.f2643c.getClass();
        this.f15335d = xc2Var;
        m9808d();
        C1478ge c1478ge = xc5.f18904b;
        synchronized (c1478ge) {
            try {
                if (c1478ge.containsKey(str)) {
                    ((List) c1478ge.get(str)).add(new WeakReference(this));
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new WeakReference(this));
                    c1478ge.put(str, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m9805a(mj4 mj4Var, ic5 ic5Var) {
        lh0.m7228k(mj4Var);
        if (((C1508h5) mj4Var.f10655e) != null) {
            m9809e().f18169f = ((C1508h5) mj4Var.f10655e).f6361w;
        }
        jb5 jb5Var = this.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/getOobConfirmationCode", this.f15337f), mj4Var, ic5Var, new me5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: b */
    public final void m9806b(zd5 zd5Var, ic5 ic5Var) {
        jb5 jb5Var = this.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/signupNewUser", this.f15337f), zd5Var, ic5Var, new rf5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: c */
    public final void m9807c(qo5 qo5Var, ic5 ic5Var) {
        jb5 jb5Var = this.f15332a;
        AbstractC3062yw.m11769E(jb5Var.m1192e("/getAccountInfo", this.f15337f), qo5Var, ic5Var, new he5(), (w92) jb5Var.f1023b);
    }

    /* JADX INFO: renamed from: d */
    public final void m9808d() {
        ad5 ad5Var;
        String strM11255a;
        ad5 ad5Var2;
        String strM11255a2;
        this.f15334c = null;
        this.f15332a = null;
        this.f15333b = null;
        String strM6429g0 = jd1.m6429g0("firebear.secureToken");
        if (TextUtils.isEmpty(strM6429g0)) {
            String str = this.f15337f;
            C1478ge c1478ge = xc5.f18903a;
            synchronized (c1478ge) {
                ad5Var2 = (ad5) c1478ge.get(str);
            }
            if (ad5Var2 != null) {
                String str2 = ad5Var2.f219a;
                strM11255a2 = xc5.m11255a(ad5Var2.f220b, str2, str2.contains(ServerSentEventKt.COLON));
            } else {
                strM11255a2 = "https://";
            }
            strM6429g0 = strM11255a2.concat("securetoken.googleapis.com/v1");
        } else {
            vc4.m10669v("Found hermetic configuration for secureToken URL: ", strM6429g0, "LocalClient");
        }
        if (this.f15334c == null) {
            this.f15334c = new jb5(m9809e(), strM6429g0);
        }
        String strM6429g1 = jd1.m6429g0("firebear.identityToolkit");
        if (TextUtils.isEmpty(strM6429g1)) {
            strM6429g1 = xc5.m11258d(this.f15337f);
        } else {
            vc4.m10669v("Found hermetic configuration for identityToolkit URL: ", strM6429g1, "LocalClient");
        }
        if (this.f15332a == null) {
            this.f15332a = new jb5(m9809e(), strM6429g1);
        }
        String strM6429g2 = jd1.m6429g0("firebear.identityToolkitV2");
        if (TextUtils.isEmpty(strM6429g2)) {
            String str3 = this.f15337f;
            C1478ge c1478ge2 = xc5.f18903a;
            synchronized (c1478ge2) {
                ad5Var = (ad5) c1478ge2.get(str3);
            }
            if (ad5Var != null) {
                String str4 = ad5Var.f219a;
                strM11255a = xc5.m11255a(ad5Var.f220b, str4, str4.contains(ServerSentEventKt.COLON));
            } else {
                strM11255a = "https://";
            }
            strM6429g2 = strM11255a.concat("identitytoolkit.googleapis.com/v2");
        } else {
            vc4.m10669v("Found hermetic configuration for identityToolkitV2 URL: ", strM6429g2, "LocalClient");
        }
        if (this.f15333b == null) {
            this.f15333b = new jb5(m9809e(), strM6429g2);
        }
        h95.m4453e(this.f15336e).getClass();
    }

    /* JADX INFO: renamed from: e */
    public final w92 m9809e() {
        if (this.f15338g == null) {
            String strM11254m = this.f15335d.m11254m();
            C0618a c0618a = this.f15336e;
            c0618a.m2200a();
            this.f15338g = new w92(c0618a.f2641a, c0618a, strM11254m);
        }
        return this.f15338g;
    }
}
