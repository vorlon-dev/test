package p000;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q83 extends o92 {

    /* JADX INFO: renamed from: n */
    public static final C2956wf f13985n = new C2956wf("addressTrackerKey");

    /* JADX INFO: renamed from: f */
    public final j83 f13986f;

    /* JADX INFO: renamed from: g */
    public final dd0 f13987g;

    /* JADX INFO: renamed from: h */
    public final ve1 f13988h;

    /* JADX INFO: renamed from: i */
    public final xp0 f13989i;

    /* JADX INFO: renamed from: j */
    public final ScheduledExecutorService f13990j;

    /* JADX INFO: renamed from: k */
    public wx4 f13991k;

    /* JADX INFO: renamed from: l */
    public Long f13992l;

    /* JADX INFO: renamed from: m */
    public final AbstractC3062yw f13993m;

    public q83(gk5 gk5Var) {
        xp0 xp0Var = xp0.f19107f;
        AbstractC3062yw abstractC3062ywMo1847k = gk5Var.mo1847k();
        this.f13993m = abstractC3062ywMo1847k;
        this.f13988h = new ve1(new ue1(this, gk5Var));
        this.f13986f = new j83();
        dd0 dd0VarMo1849r = gk5Var.mo1849r();
        jd1.m6448t(dd0VarMo1849r, "syncContext");
        this.f13987g = dd0VarMo1849r;
        ScheduledExecutorService scheduledExecutorServiceMo1848q = gk5Var.mo1848q();
        jd1.m6448t(scheduledExecutorServiceMo1848q, "timeService");
        this.f13990j = scheduledExecutorServiceMo1848q;
        this.f13989i = xp0Var;
        abstractC3062ywMo1847k.mo4751q(1, "OutlierDetection lb created.");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m9166g(List list) {
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((ls0) it.next()).f10154a.size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList m9167h(j83 j83Var, int i) {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = j83Var.values().iterator();
        while (it.hasNext()) {
            i83 i83Var = (i83) it.next();
            if (i83Var.m4858c() >= i) {
                arrayList.add(i83Var);
            }
        }
        return arrayList;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: a */
    public final j64 mo4461a(l92 l92Var) {
        ve1 ve1Var = this.f13988h;
        j83 j83Var = this.f13986f;
        AbstractC3062yw abstractC3062yw = this.f13993m;
        abstractC3062yw.mo4752r("Received resolution result: {0}", new Object[]{l92Var}, 1);
        l83 l83Var = (l83) l92Var.f9742c;
        ArrayList<SocketAddress> arrayList = new ArrayList();
        Iterator it = l92Var.f9740a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((ls0) it.next()).f10154a);
        }
        j83Var.keySet().retainAll(arrayList);
        Iterator it2 = j83Var.f8259a.values().iterator();
        while (it2.hasNext()) {
            ((i83) it2.next()).f7040a = l83Var;
        }
        HashMap map = j83Var.f8259a;
        for (SocketAddress socketAddress : arrayList) {
            if (!map.containsKey(socketAddress)) {
                map.put(socketAddress, new i83(l83Var));
            }
        }
        sx3 sx3Var = l83Var.f9733g;
        Long l = l83Var.f9727a;
        ve1Var.m10676i(sx3Var.f15745a);
        if (l83Var.f9731e == null && l83Var.f9732f == null) {
            wx4 wx4Var = this.f13991k;
            if (wx4Var != null) {
                wx4Var.m11116b();
                this.f13992l = null;
                for (i83 i83Var : j83Var.f8259a.values()) {
                    if (i83Var.m4859d()) {
                        i83Var.m4860e();
                    }
                    i83Var.f7044e = 0;
                }
            }
        } else {
            Long lValueOf = this.f13992l == null ? l : Long.valueOf(Math.max(0L, l.longValue() - (this.f13989i.m11360h() - this.f13992l.longValue())));
            wx4 wx4Var2 = this.f13991k;
            if (wx4Var2 != null) {
                wx4Var2.m11116b();
                for (i83 i83Var2 : j83Var.f8259a.values()) {
                    se3 se3Var = i83Var2.f7041b;
                    ((AtomicLong) se3Var.f15404b).set(0L);
                    ((AtomicLong) se3Var.f15405c).set(0L);
                    se3 se3Var2 = i83Var2.f7042c;
                    ((AtomicLong) se3Var2.f15404b).set(0L);
                    ((AtomicLong) se3Var2.f15405c).set(0L);
                }
            }
            dd0 dd0Var = this.f13987g;
            uk0 uk0Var = new uk0(this, l83Var, abstractC3062yw, 5);
            long jLongValue = lValueOf.longValue();
            long jLongValue2 = l.longValue();
            ScheduledExecutorService scheduledExecutorService = this.f13990j;
            dd0Var.getClass();
            ya4 ya4Var = new ya4(uk0Var);
            this.f13991k = new wx4(ya4Var, scheduledExecutorService.scheduleWithFixedDelay(new xa4(dd0Var, ya4Var, uk0Var, jLongValue2), jLongValue, jLongValue2, TimeUnit.NANOSECONDS));
        }
        C3045yf c3045yf = C3045yf.f19635b;
        ve1Var.mo6502d(new l92(l92Var.f9740a, l92Var.f9741b, l83Var.f9733g.f15746b));
        return j64.f8217e;
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: c */
    public final void mo4462c(j64 j64Var) {
        this.f13988h.mo4462c(j64Var);
    }

    @Override // p000.o92
    /* JADX INFO: renamed from: f */
    public final void mo4464f() {
        this.f13988h.mo4464f();
    }
}
