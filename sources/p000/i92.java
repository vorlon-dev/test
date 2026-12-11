package p000;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i92 {

    /* JADX INFO: renamed from: k */
    public static final Object f7059k = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f7060a = new Object();

    /* JADX INFO: renamed from: b */
    public final rs3 f7061b = new rs3();

    /* JADX INFO: renamed from: c */
    public int f7062c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f7063d;

    /* JADX INFO: renamed from: e */
    public volatile Object f7064e;

    /* JADX INFO: renamed from: f */
    public volatile Object f7065f;

    /* JADX INFO: renamed from: g */
    public int f7066g;

    /* JADX INFO: renamed from: h */
    public boolean f7067h;

    /* JADX INFO: renamed from: i */
    public boolean f7068i;

    /* JADX INFO: renamed from: j */
    public final RunnableC0022af f7069j;

    public i92() {
        Object obj = f7059k;
        this.f7065f = obj;
        this.f7069j = new RunnableC0022af(this, 11);
        this.f7064e = obj;
        this.f7066g = -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m4861a(String str) {
        C2652pd.m8829F().f13340o.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        C0522cg.m1953m(n32.m7633i("Cannot invoke ", str, " on a background thread"));
    }

    /* JADX INFO: renamed from: b */
    public final void m4862b(h92 h92Var) {
        if (h92Var.f6440b) {
            if (!h92Var.mo3577e()) {
                h92Var.m4447a(false);
                return;
            }
            int i = h92Var.f6441c;
            int i2 = this.f7066g;
            if (i >= i2) {
                return;
            }
            h92Var.f6441c = i2;
            h92Var.f6439a.mo121l(this.f7064e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4863c(h92 h92Var) {
        if (this.f7067h) {
            this.f7068i = true;
            return;
        }
        this.f7067h = true;
        do {
            this.f7068i = false;
            if (h92Var != null) {
                m4862b(h92Var);
                h92Var = null;
            } else {
                rs3 rs3Var = this.f7061b;
                rs3Var.getClass();
                ps3 ps3Var = new ps3(rs3Var);
                rs3Var.f14990c.put(ps3Var, Boolean.FALSE);
                while (ps3Var.hasNext()) {
                    m4862b((h92) ((Map.Entry) ps3Var.next()).getValue());
                    if (this.f7068i) {
                        break;
                    }
                }
            }
        } while (this.f7068i);
        this.f7067h = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m4864d(f72 f72Var, a23 a23Var) {
        Object obj;
        m4861a("observe");
        if (((i72) f72Var.getLifecycle()).f7024d == v62.f17489a) {
            return;
        }
        g92 g92Var = new g92(this, f72Var, a23Var);
        rs3 rs3Var = this.f7061b;
        os3 os3VarMo9008a = rs3Var.mo9008a(a23Var);
        if (os3VarMo9008a != null) {
            obj = os3VarMo9008a.f12891b;
        } else {
            os3 os3Var = new os3(a23Var, g92Var);
            rs3Var.f14991d++;
            os3 os3Var2 = rs3Var.f14989b;
            if (os3Var2 == null) {
                rs3Var.f14988a = os3Var;
                rs3Var.f14989b = os3Var;
            } else {
                os3Var2.f12892c = os3Var;
                os3Var.f12893d = os3Var2;
                rs3Var.f14989b = os3Var;
            }
            obj = null;
        }
        h92 h92Var = (h92) obj;
        if (h92Var != null && !h92Var.mo4079d(f72Var)) {
            C0522cg.m1952l("Cannot add the same observer with different lifecycles");
        } else {
            if (h92Var != null) {
                return;
            }
            f72Var.getLifecycle().mo4828a(g92Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo4867g(a23 a23Var) {
        m4861a("removeObserver");
        h92 h92Var = (h92) this.f7061b.mo9009b(a23Var);
        if (h92Var == null) {
            return;
        }
        h92Var.mo4078c();
        h92Var.m4447a(false);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo4868h(Object obj);

    /* JADX INFO: renamed from: e */
    public void mo4865e() {
    }

    /* JADX INFO: renamed from: f */
    public void mo4866f() {
    }
}
