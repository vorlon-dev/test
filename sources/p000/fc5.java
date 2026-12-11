package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fc5 extends hd5 {

    /* JADX INFO: renamed from: e */
    public final transient int f4949e;

    /* JADX INFO: renamed from: f */
    public final transient int f4950f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ hd5 f4951v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc5(hd5 hd5Var, int i, int i2) {
        super(0);
        this.f4951v = hd5Var;
        this.f4949e = i;
        this.f4950f = i2;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: d */
    public final Object[] mo3595d() {
        return this.f4951v.mo3595d();
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: e */
    public final int mo3596e() {
        return this.f4951v.mo3596e() + this.f4949e;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: f */
    public final int mo3597f() {
        return this.f4951v.mo3596e() + this.f4949e + this.f4950f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nz1.m7899O(i, this.f4950f);
        return this.f4951v.get(i + this.f4949e);
    }

    @Override // p000.hd5, java.util.List
    /* JADX INFO: renamed from: j */
    public final hd5 subList(int i, int i2) {
        nz1.m7900P(i, i2, this.f4950f);
        int i3 = this.f4949e;
        return this.f4951v.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4950f;
    }
}
