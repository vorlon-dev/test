package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sk2 implements wt3 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2817t1 f15501a;

    /* JADX INFO: renamed from: b */
    public final ko4 f15502b;

    /* JADX INFO: renamed from: c */
    public final ev0 f15503c;

    public sk2(ko4 ko4Var, ev0 ev0Var, AbstractC2817t1 abstractC2817t1) {
        this.f15502b = ko4Var;
        ev0Var.getClass();
        this.f15503c = ev0Var;
        this.f15501a = abstractC2817t1;
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: a */
    public final boolean mo9542a(kb1 kb1Var, kb1 kb1Var2) {
        this.f15502b.getClass();
        return kb1Var.unknownFields.equals(kb1Var2.unknownFields);
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: b */
    public final void mo9543b(Object obj, a10 a10Var, dv0 dv0Var) {
        this.f15502b.getClass();
        ko4.m6887a(obj);
        this.f15503c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: c */
    public final int mo9544c(kb1 kb1Var) {
        this.f15502b.getClass();
        return kb1Var.unknownFields.hashCode();
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: d */
    public final void mo9545d(Object obj, r55 r55Var) {
        this.f15503c.getClass();
        ba0.m1387z(obj);
        throw null;
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: e */
    public final int mo9546e(kb1 kb1Var) {
        this.f15502b.getClass();
        jo4 jo4Var = kb1Var.unknownFields;
        int i = jo4Var.f8596d;
        if (i != -1) {
            return i;
        }
        int iM1735f = 0;
        for (int i2 = 0; i2 < jo4Var.f8593a; i2++) {
            int i3 = jo4Var.f8594b[i2] >>> 3;
            iM1735f += c10.m1735f(3, (C1454fu) jo4Var.f8595c[i2]) + c10.m1738i(i3) + c10.m1737h(2) + (c10.m1737h(1) * 2);
        }
        jo4Var.f8596d = iM1735f;
        return iM1735f;
    }

    @Override // p000.wt3
    public final boolean isInitialized(Object obj) {
        this.f15503c.getClass();
        ba0.m1387z(obj);
        throw null;
    }

    @Override // p000.wt3
    public final void makeImmutable(Object obj) {
        this.f15502b.getClass();
        jo4 jo4Var = ((kb1) obj).unknownFields;
        if (jo4Var.f8597e) {
            jo4Var.f8597e = false;
        }
        this.f15503c.getClass();
        ba0.m1387z(obj);
        throw null;
    }

    @Override // p000.wt3
    public final void mergeFrom(Object obj, Object obj2) {
        zt3.m12064k(this.f15502b, obj, obj2);
    }

    @Override // p000.wt3
    public final kb1 newInstance() {
        AbstractC2817t1 abstractC2817t1 = this.f15501a;
        return abstractC2817t1 instanceof kb1 ? ((kb1) abstractC2817t1).m6715i() : ((ib1) ((kb1) abstractC2817t1).mo3380c(5)).m4893c();
    }
}
