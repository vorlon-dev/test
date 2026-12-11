package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uj5 extends zj5 {

    /* JADX INFO: renamed from: c */
    public final transient int f17047c;

    /* JADX INFO: renamed from: d */
    public final transient int f17048d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ zj5 f17049e;

    public uj5(zj5 zj5Var, int i, int i2) {
        this.f17049e = zj5Var;
        this.f17047c = i;
        this.f17048d = i2;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: b */
    public final int mo4963b() {
        return this.f17049e.mo4964c() + this.f17047c + this.f17048d;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: c */
    public final int mo4964c() {
        return this.f17049e.mo4964c() + this.f17047c;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: d */
    public final Object[] mo4965d() {
        return this.f17049e.mo4965d();
    }

    @Override // p000.zj5, java.util.List
    /* JADX INFO: renamed from: e */
    public final zj5 subList(int i, int i2) {
        rl5.m9575L(i, i2, this.f17048d);
        int i3 = this.f17047c;
        return this.f17049e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        rl5.m9568E(i, this.f17048d);
        return this.f17049e.get(i + this.f17047c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17048d;
    }
}
