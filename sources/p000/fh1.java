package p000;

import android.app.Activity;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fh1 {
    private static final C1441a Companion = new C1441a(null);

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f5043j = 0;

    /* JADX INFO: renamed from: a */
    public final String f5044a;

    /* JADX INFO: renamed from: b */
    public final l91 f5045b;

    /* JADX INFO: renamed from: c */
    public final l91 f5046c;

    /* JADX INFO: renamed from: d */
    public final ba1 f5047d;

    /* JADX INFO: renamed from: e */
    public d50 f5048e;

    /* JADX INFO: renamed from: f */
    public AbstractC2691q6 f5049f;

    /* JADX INFO: renamed from: g */
    public C2644p6 f5050g;

    /* JADX INFO: renamed from: h */
    public boolean f5051h;

    /* JADX INFO: renamed from: i */
    public boolean f5052i;

    public fh1(String str, hl1 hl1Var, l91 l91Var, l91 l91Var2, ba1 ba1Var) {
        str.getClass();
        l91Var.getClass();
        l91Var2.getClass();
        ba1Var.getClass();
        this.f5044a = str;
        this.f5045b = l91Var;
        this.f5046c = l91Var2;
        this.f5047d = ba1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m3617a(d50 d50Var) {
        this.f5048e = d50Var;
        this.f5049f = d50Var.getActivityResultRegistry();
        int i = 0;
        C2644p6 c2644p6M9052d = d50Var.getActivityResultRegistry().m9052d("com.onesignal.core.permissions.HOST_PROMPT#".concat(this.f5044a), new C1427f6(i), new eh1(this, i));
        if (!((Boolean) this.f5046c.invoke()).booleanValue()) {
            this.f5050g = c2644p6M9052d;
        } else {
            c2644p6M9052d.m8755b();
            this.f5050g = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m3618b(Activity activity) {
        Object objM1370i;
        if (activity == null) {
            return null;
        }
        try {
            objM1370i = Result.m12273constructorimpl(Boolean.valueOf(ym4.m11672E(activity, this.f5044a)));
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        return (Boolean) (Result.m12279isFailureimpl(objM1370i) ? null : objM1370i);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3619c(Activity activity) {
        activity.getClass();
        Boolean boolM3618b = m3618b(activity);
        this.f5052i = boolM3618b != null ? boolM3618b.booleanValue() : false;
        if (!(activity instanceof d50)) {
            return false;
        }
        this.f5051h = true;
        m3617a((d50) activity);
        C2644p6 c2644p6 = this.f5050g;
        String str = this.f5044a;
        if (c2644p6 != null) {
            c2644p6.m8754a(str);
        }
        String strM7633i = n32.m7633i("Prompting for ", str, " on the host activity result registry.");
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM7633i, null);
        return true;
    }

    /* JADX INFO: renamed from: fh1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1441a {
        public /* synthetic */ C1441a(si0 si0Var) {
            this();
        }

        private C1441a() {
        }
    }
}
