package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qh5 extends id5 {

    /* JADX INFO: renamed from: e */
    public final transient int f14158e;

    /* JADX INFO: renamed from: f */
    public final transient int f14159f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ id5 f14160v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh5(id5 id5Var, int i, int i2) {
        super(1);
        this.f14160v = id5Var;
        this.f14158e = i;
        this.f14159f = i2;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: a */
    public final int mo3122a() {
        return this.f14160v.mo3124c() + this.f14158e + this.f14159f;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: c */
    public final int mo3124c() {
        return this.f14160v.mo3124c() + this.f14158e;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: g */
    public final Object[] mo3125g() {
        return this.f14160v.mo3125g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        oq4.m8588a0(i, this.f14159f);
        return this.f14160v.get(i + this.f14158e);
    }

    @Override // p000.id5, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final id5 subList(int i, int i2) {
        oq4.m8590b0(i, i2, this.f14159f);
        int i3 = this.f14158e;
        return (id5) this.f14160v.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14159f;
    }
}
