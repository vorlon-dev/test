package p000;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hg2 extends of2 {

    /* JADX INFO: renamed from: c */
    public static final ReferenceQueue f6600c = new ReferenceQueue();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f6601d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final Logger f6602e = Logger.getLogger(hg2.class.getName());

    /* JADX INFO: renamed from: a */
    public final eg2 f6603a;

    /* JADX INFO: renamed from: b */
    public final gg2 f6604b;

    public hg2(eg2 eg2Var) {
        this.f6603a = eg2Var;
        this.f6604b = new gg2(this, eg2Var, f6600c, f6601d);
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: f */
    public final String mo1453f() {
        return this.f6603a.f4366t.mo1453f();
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: g */
    public final AbstractC2634oz mo1454g(sl2 sl2Var, C0447av c0447av) {
        return this.f6603a.f4366t.mo1454g(sl2Var, c0447av);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: h */
    public final boolean mo3387h(long j) {
        return this.f6603a.mo3387h(j);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: i */
    public final void mo3388i() {
        this.f6603a.mo3388i();
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: j */
    public final x60 mo3389j() {
        return this.f6603a.mo3389j();
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: k */
    public final void mo3390k(x60 x60Var, gf1 gf1Var) {
        this.f6603a.mo3390k(x60Var, gf1Var);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: l */
    public final of2 mo3391l() {
        gg2 gg2Var = this.f6604b;
        if (!gg2Var.f5865e.getAndSet(true)) {
            gg2Var.clear();
        }
        eg2 eg2Var = this.f6603a;
        eg2Var.m3396u();
        return eg2Var;
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: m */
    public final of2 mo3392m() {
        gg2 gg2Var = this.f6604b;
        if (!gg2Var.f5865e.getAndSet(true)) {
            gg2Var.clear();
        }
        eg2 eg2Var = this.f6603a;
        eg2Var.mo3392m();
        return eg2Var;
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f6603a, "delegate");
        return u11VarM9565A.toString();
    }
}
