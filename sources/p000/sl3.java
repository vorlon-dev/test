package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sl3 extends yl2 {

    /* JADX INFO: renamed from: a */
    public final g60 f15528a;

    /* JADX INFO: renamed from: b */
    public final c94 f15529b;

    /* JADX INFO: renamed from: c */
    public final bb4 f15530c;

    /* JADX INFO: renamed from: sl3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2798a extends o52 implements l91 {
        public C2798a() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            Object next;
            Iterator it = sl3.this.f15529b.m7277i().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((b94) next).getType() == p94.PUSH) {
                    return (b94) next;
                }
            }
            next = null;
            return (b94) next;
        }
    }

    public sl3(g60 g60Var, c94 c94Var) {
        g60Var.getClass();
        c94Var.getClass();
        this.f15528a = g60Var;
        this.f15529b = c94Var;
        this.f15530c = new bb4(new C2798a());
    }

    @Override // p000.yl2
    /* JADX INFO: renamed from: a */
    public final boolean mo9862a() {
        return ((e60) this.f15528a.m10556a()).getPushSubscriptionId() == null && ((b94) this.f15530c.getValue()) != null;
    }

    @Override // p000.yl2
    /* JADX INFO: renamed from: b */
    public final void mo9863b() {
        e60 e60Var = (e60) this.f15528a.m10556a();
        b94 b94Var = (b94) this.f15530c.getValue();
        e60Var.m3318G(b94Var != null ? b94Var.getId() : null);
    }
}
