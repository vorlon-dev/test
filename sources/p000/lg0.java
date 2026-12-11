package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public int f9886a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9887b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tg0 f9888c;

    /* JADX INFO: renamed from: d */
    public int f9889d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(tg0 tg0Var, z80 z80Var) {
        super(z80Var);
        this.f9888c = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9887b = obj;
        this.f9889d |= Integer.MIN_VALUE;
        return tg0.m10017e(this.f9888c, this);
    }
}
