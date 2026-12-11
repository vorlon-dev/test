package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ur3 extends z80 {

    /* JADX INFO: renamed from: a */
    public dr2 f17144a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17145b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ by3 f17146c;

    /* JADX INFO: renamed from: d */
    public int f17147d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur3(by3 by3Var, z80 z80Var) {
        super(z80Var);
        this.f17146c = by3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17145b = obj;
        this.f17147d |= Integer.MIN_VALUE;
        return this.f17146c.m1701r(this);
    }
}
