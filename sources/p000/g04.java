package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g04 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f5485a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h04 f5486b;

    /* JADX INFO: renamed from: c */
    public int f5487c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(h04 h04Var, z80 z80Var) {
        super(z80Var);
        this.f5486b = h04Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5485a = obj;
        this.f5487c |= Integer.MIN_VALUE;
        return this.f5486b.m4355c(null, this);
    }
}
