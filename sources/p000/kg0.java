package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public fr2 f9189a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9190b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tg0 f9191c;

    /* JADX INFO: renamed from: d */
    public int f9192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg0(tg0 tg0Var, z80 z80Var) {
        super(z80Var);
        this.f9191c = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9190b = obj;
        this.f9192d |= Integer.MIN_VALUE;
        return tg0.m10016d(this.f9191c, this);
    }
}
