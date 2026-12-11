package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class pe6 implements mg2 {

    /* JADX INFO: renamed from: d */
    public static final pe6 f13392d = new pe6(true, null, null);

    /* JADX INFO: renamed from: a */
    public boolean f13393a;

    /* JADX INFO: renamed from: b */
    public final Object f13394b;

    /* JADX INFO: renamed from: c */
    public Object f13395c;

    public pe6() {
        this.f13394b = new ArrayList();
        this.f13395c = new HashMap();
        this.f13393a = false;
    }

    /* JADX INFO: renamed from: f */
    public static pe6 m8888f(String str) {
        return new pe6(false, str, null);
    }

    /* JADX INFO: renamed from: g */
    public static pe6 m8889g(String str, Exception exc) {
        return new pe6(false, str, exc);
    }

    /* JADX INFO: renamed from: a */
    public void m8890a(ScheduledFuture scheduledFuture) {
        synchronized (this.f13394b) {
            try {
                if (!this.f13393a) {
                    this.f13395c = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8891b(boolean z) {
        iz1 iz1Var = (iz1) this.f13395c;
        iz1Var.f7654k.execute(new cz1(iz1Var, (ez1) this.f13394b, z));
    }

    /* JADX INFO: renamed from: c */
    public void m8892c(j64 j64Var) {
        iz1 iz1Var = (iz1) this.f13395c;
        iz1Var.f7652i.mo4752r("{0} SHUTDOWN with {1}", new Object[]{((ez1) this.f13394b).mo1996c(), iz1.m5811i(j64Var)}, 2);
        this.f13393a = true;
        iz1Var.f7654k.execute(new t45(24, this, j64Var));
    }

    /* JADX INFO: renamed from: d */
    public void m8893d() {
        jd1.m6401A(this.f13393a, "transportShutdown() must be called before transportTerminated().");
        iz1 iz1Var = (iz1) this.f13395c;
        AbstractC3062yw abstractC3062yw = iz1Var.f7652i;
        ez1 ez1Var = (ez1) this.f13394b;
        abstractC3062yw.mo4752r("{0} Terminated", new Object[]{ez1Var.mo1996c()}, 2);
        dd0 dd0Var = iz1Var.f7654k;
        dd0Var.execute(new cz1(iz1Var, ez1Var, false));
        Iterator it = iz1Var.f7653j.iterator();
        if (!it.hasNext()) {
            dd0Var.execute(new gz1(this, 1));
        } else if (it.next() != null) {
            xh2.m11303i();
        } else {
            ez1Var.getAttributes();
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public String mo8894e() {
        return (String) this.f13394b;
    }

    public pe6(boolean z, String str, Exception exc) {
        this.f13393a = z;
        this.f13394b = str;
        this.f13395c = exc;
    }

    public pe6(iz1 iz1Var, ez1 ez1Var) {
        this.f13395c = iz1Var;
        this.f13393a = false;
        this.f13394b = ez1Var;
    }

    public pe6(Object obj) {
        this.f13394b = obj;
    }
}
