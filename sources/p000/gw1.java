package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gw1 extends ir1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ur1 f6212c;

    public gw1(ur1 ur1Var) {
        this.f6212c = ur1Var;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return this.f6212c.mo425f();
    }

    @Override // java.util.List
    public final Object get(int i) {
        ur1 ur1Var = this.f6212c;
        switch (ur1Var.f17142d) {
            case 0:
                l13 l13Var = ((an3) ur1Var.f17143e).f443e;
                jd1.m6446r(i, l13Var.f9608c);
                return new k13(l13Var, i);
            default:
                l13 l13Var2 = ((an3) ur1Var.f17143e).f443e;
                jd1.m6446r(i, l13Var2.f9608c);
                return l13Var2.f9606a[i];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6212c.size();
    }
}
