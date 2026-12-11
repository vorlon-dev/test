package p000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iz1 implements ry1 {

    /* JADX INFO: renamed from: a */
    public final vy1 f7644a;

    /* JADX INFO: renamed from: b */
    public final String f7645b;

    /* JADX INFO: renamed from: c */
    public final jc4 f7646c;

    /* JADX INFO: renamed from: d */
    public final wx4 f7647d;

    /* JADX INFO: renamed from: e */
    public final p00 f7648e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f7649f;

    /* JADX INFO: renamed from: g */
    public final py1 f7650g;

    /* JADX INFO: renamed from: h */
    public final by3 f7651h;

    /* JADX INFO: renamed from: i */
    public final AbstractC3062yw f7652i;

    /* JADX INFO: renamed from: j */
    public final List f7653j;

    /* JADX INFO: renamed from: k */
    public final dd0 f7654k;

    /* JADX INFO: renamed from: l */
    public final fz1 f7655l;

    /* JADX INFO: renamed from: m */
    public volatile List f7656m;

    /* JADX INFO: renamed from: n */
    public uu0 f7657n;

    /* JADX INFO: renamed from: o */
    public final p64 f7658o;

    /* JADX INFO: renamed from: p */
    public wx4 f7659p;

    /* JADX INFO: renamed from: q */
    public wx4 f7660q;

    /* JADX INFO: renamed from: r */
    public ng2 f7661r;

    /* JADX INFO: renamed from: u */
    public ez1 f7664u;

    /* JADX INFO: renamed from: v */
    public volatile ez1 f7665v;

    /* JADX INFO: renamed from: x */
    public j64 f7667x;

    /* JADX INFO: renamed from: s */
    public final ArrayList f7662s = new ArrayList();

    /* JADX INFO: renamed from: t */
    public final zy1 f7663t = new zy1(this, 0);

    /* JADX INFO: renamed from: w */
    public volatile y60 f7666w = y60.m11493a(x60.f18736d);

    public iz1(List list, String str, jc4 jc4Var, C3060yu c3060yu, ScheduledExecutorService scheduledExecutorService, x94 x94Var, dd0 dd0Var, wx4 wx4Var, py1 py1Var, by3 by3Var, C1499gx c1499gx, vy1 vy1Var, AbstractC3062yw abstractC3062yw, ArrayList arrayList) {
        jd1.m6448t(list, "addressGroups");
        jd1.m6443o(!list.isEmpty(), "addressGroups is empty");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jd1.m6448t(it.next(), "addressGroups contains null entry");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f7656m = listUnmodifiableList;
        fz1 fz1Var = new fz1();
        fz1Var.f5471a = listUnmodifiableList;
        this.f7655l = fz1Var;
        this.f7645b = str;
        this.f7646c = jc4Var;
        this.f7648e = c3060yu;
        this.f7649f = scheduledExecutorService;
        this.f7658o = (p64) x94Var.get();
        this.f7654k = dd0Var;
        this.f7647d = wx4Var;
        this.f7650g = py1Var;
        this.f7651h = by3Var;
        jd1.m6448t(c1499gx, "channelTracer");
        jd1.m6448t(vy1Var, "logId");
        this.f7644a = vy1Var;
        jd1.m6448t(abstractC3062yw, "channelLogger");
        this.f7652i = abstractC3062yw;
        this.f7653j = arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static void m5809f(iz1 iz1Var, x60 x60Var) {
        iz1Var.f7654k.m3049f();
        iz1Var.m5812h(y60.m11493a(x60Var));
    }

    /* JADX INFO: renamed from: g */
    public static void m5810g(iz1 iz1Var) {
        SocketAddress socketAddress;
        dj1 dj1Var;
        fz1 fz1Var = iz1Var.f7655l;
        dd0 dd0Var = iz1Var.f7654k;
        dd0Var.m3049f();
        jd1.m6401A(iz1Var.f7659p == null, "Should have no reconnectTask scheduled");
        if (fz1Var.f5472b == 0 && fz1Var.f5473c == 0) {
            p64 p64Var = iz1Var.f7658o;
            p64Var.f13188b = false;
            p64Var.m8757b();
        }
        SocketAddress socketAddress2 = (SocketAddress) ((ls0) fz1Var.f5471a.get(fz1Var.f5472b)).f10154a.get(fz1Var.f5473c);
        if (socketAddress2 instanceof dj1) {
            dj1Var = (dj1) socketAddress2;
            socketAddress = dj1Var.f3735b;
        } else {
            socketAddress = socketAddress2;
            dj1Var = null;
        }
        C3045yf c3045yf = ((ls0) fz1Var.f5471a.get(fz1Var.f5472b)).f10155b;
        String str = (String) c3045yf.f19636a.get(ls0.f10153d);
        o00 o00Var = new o00();
        o00Var.f11499a = "unknown-authority";
        o00Var.f11500b = C3045yf.f19635b;
        if (str == null) {
            str = iz1Var.f7645b;
        }
        jd1.m6448t(str, "authority");
        o00Var.f11499a = str;
        o00Var.f11500b = c3045yf;
        o00Var.f11501c = dj1Var;
        hz1 hz1Var = new hz1();
        hz1Var.f6870r = iz1Var.f7644a;
        ez1 ez1Var = new ez1(iz1Var.f7648e.mo2862x(socketAddress, o00Var, hz1Var), iz1Var.f7651h);
        hz1Var.f6870r = ez1Var.mo1996c();
        iz1Var.f7664u = ez1Var;
        iz1Var.f7662s.add(ez1Var);
        Runnable runnableMo1998e = ez1Var.mo1998e(new pe6(iz1Var, ez1Var));
        if (runnableMo1998e != null) {
            dd0Var.m3045b(runnableMo1998e);
        }
        iz1Var.f7652i.mo4752r("Started transport {0}", new Object[]{hz1Var.f6870r}, 2);
    }

    /* JADX INFO: renamed from: i */
    public static String m5811i(j64 j64Var) {
        StringBuilder sb = new StringBuilder();
        i64 i64Var = j64Var.f8230a;
        Throwable th = j64Var.f8232c;
        sb.append(i64Var);
        String str = j64Var.f8231b;
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        if (th != null) {
            sb.append("[");
            sb.append(th);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // p000.ry1
    /* JADX INFO: renamed from: c */
    public final vy1 mo1996c() {
        return this.f7644a;
    }

    /* JADX INFO: renamed from: h */
    public final void m5812h(y60 y60Var) {
        this.f7654k.m3049f();
        if (this.f7666w.f19441a != y60Var.f19441a) {
            jd1.m6401A(this.f7666w.f19441a != x60.f18737e, "Cannot transition out of SHUTDOWN to " + y60Var);
            this.f7666w = y60Var;
            ((n92) this.f7647d.f18595b).mo1907a(y60Var);
        }
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10229a(this.f7644a.f17961c, "logId");
        u11VarM9565A.m10230b(this.f7656m, "addressGroups");
        return u11VarM9565A.toString();
    }
}
