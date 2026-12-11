package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ig0 extends z80 {

    /* JADX INFO: renamed from: a */
    public fr2 f7187a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f7188b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tg0 f7189c;

    /* JADX INFO: renamed from: d */
    public int f7190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig0(tg0 tg0Var, z80 z80Var) {
        super(z80Var);
        this.f7189c = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f7188b = obj;
        this.f7190d |= Integer.MIN_VALUE;
        return tg0.m10014b(this.f7189c, this);
    }
}
