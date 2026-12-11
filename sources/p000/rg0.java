package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public zl3 f14736a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14737b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tg0 f14738c;

    /* JADX INFO: renamed from: d */
    public int f14739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg0(tg0 tg0Var, z80 z80Var) {
        super(z80Var);
        this.f14738c = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14737b = obj;
        this.f14739d |= Integer.MIN_VALUE;
        return this.f14738c.m10023j(null, false, this);
    }
}
