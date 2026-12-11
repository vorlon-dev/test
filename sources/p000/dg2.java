package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dg2 extends rl5 {

    /* JADX INFO: renamed from: A */
    public boolean f3661A;

    /* JADX INFO: renamed from: B */
    public wx4 f3662B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ eg2 f3663C;

    /* JADX INFO: renamed from: e */
    public final j92 f3664e;

    /* JADX INFO: renamed from: f */
    public final vy1 f3665f;

    /* JADX INFO: renamed from: v */
    public final C3112zw f3666v;

    /* JADX INFO: renamed from: w */
    public final C1499gx f3667w;

    /* JADX INFO: renamed from: x */
    public List f3668x;

    /* JADX INFO: renamed from: y */
    public iz1 f3669y;

    /* JADX INFO: renamed from: z */
    public boolean f3670z;

    public dg2(eg2 eg2Var, j92 j92Var) {
        this.f3663C = eg2Var;
        List list = j92Var.f8281b;
        this.f3668x = list;
        Logger logger = eg2.f4310d0;
        this.f3664e = j92Var;
        vy1 vy1Var = new vy1(vy1.f17958d.incrementAndGet(), "Subchannel", eg2Var.f4366t.mo1453f());
        this.f3665f = vy1Var;
        xp0 xp0Var = eg2Var.f4358l;
        C1499gx c1499gx = new C1499gx(vy1Var, xp0Var.m11360h(), "Subchannel for " + list);
        this.f3667w = c1499gx;
        this.f3666v = new C3112zw(c1499gx, xp0Var);
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: B */
    public final void mo3076B(List list) {
        this.f3663C.f4359m.m3049f();
        this.f3668x = list;
        iz1 iz1Var = this.f3669y;
        iz1Var.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jd1.m6448t(it.next(), "newAddressGroups contains null entry");
        }
        jd1.m6443o(!list.isEmpty(), "newAddressGroups is empty");
        iz1Var.f7654k.execute(new t45(23, iz1Var, Collections.unmodifiableList(new ArrayList(list))));
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: k */
    public final List mo3077k() {
        this.f3663C.f4359m.m3049f();
        jd1.m6401A(this.f3670z, "not started");
        return this.f3668x;
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: l */
    public final C3045yf mo3078l() {
        return this.f3664e.f8282c;
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: m */
    public final AbstractC3062yw mo3079m() {
        return this.f3666v;
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: o */
    public final Object mo3080o() {
        jd1.m6401A(this.f3670z, "Subchannel is not started");
        return this.f3669y;
    }

    public final String toString() {
        return this.f3665f.toString();
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: v */
    public final void mo3081v() {
        this.f3663C.f4359m.m3049f();
        jd1.m6401A(this.f3670z, "not started");
        iz1 iz1Var = this.f3669y;
        if (iz1Var.f7665v != null) {
            return;
        }
        iz1Var.f7654k.execute(new az1(iz1Var, 1));
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: w */
    public final void mo3082w() {
        wx4 wx4Var;
        eg2 eg2Var = this.f3663C;
        eg2Var.f4359m.m3049f();
        if (this.f3669y == null) {
            this.f3661A = true;
            return;
        }
        if (!this.f3661A) {
            this.f3661A = true;
        } else {
            if (!eg2Var.f4326I || (wx4Var = this.f3662B) == null) {
                return;
            }
            wx4Var.m11116b();
            this.f3662B = null;
        }
        if (!eg2Var.f4326I) {
            this.f3662B = eg2Var.f4359m.m3046c(new yb2(new RunnableC0022af(this, 14)), 5L, TimeUnit.SECONDS, eg2Var.f4352f.f20011a.f3399d);
        } else {
            iz1 iz1Var = this.f3669y;
            iz1Var.f7654k.execute(new bz1(iz1Var, eg2.f4313g0, 0));
        }
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: x */
    public final void mo3083x(n92 n92Var) {
        eg2 eg2Var = this.f3663C;
        eg2Var.f4359m.m3049f();
        jd1.m6401A(!this.f3670z, "already started");
        jd1.m6401A(!this.f3661A, "already shutdown");
        jd1.m6401A(!eg2Var.f4326I, "Channel is being terminated");
        this.f3670z = true;
        List list = this.f3664e.f8281b;
        String strMo1453f = eg2Var.f4366t.mo1453f();
        jc4 jc4Var = eg2Var.f4365s;
        C3060yu c3060yu = eg2Var.f4352f;
        ScheduledExecutorService scheduledExecutorService = c3060yu.f20011a.f3399d;
        x94 x94Var = eg2Var.f4362p;
        dd0 dd0Var = eg2Var.f4359m;
        wx4 wx4Var = new wx4(this, n92Var, 9, false);
        py1 py1Var = eg2Var.f4333P;
        eg2Var.f4329L.getClass();
        iz1 iz1Var = new iz1(list, strMo1453f, jc4Var, c3060yu, scheduledExecutorService, x94Var, dd0Var, wx4Var, py1Var, new by3(3), this.f3667w, this.f3665f, this.f3666v, eg2Var.f4367u);
        eg2Var.f4331N.m4346b(new oy1("Child Subchannel started", ny1.f11455a, eg2Var.f4358l.m11360h(), iz1Var));
        this.f3669y = iz1Var;
        eg2Var.f4318A.add(iz1Var);
    }
}
