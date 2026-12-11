package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mx1 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f10856a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10857b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ nx1 f10858c;

    /* JADX INFO: renamed from: d */
    public int f10859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx1(nx1 nx1Var, z80 z80Var) {
        super(z80Var);
        this.f10858c = nx1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10857b = obj;
        this.f10859d |= Integer.MIN_VALUE;
        return this.f10858c.m7886a(null, this);
    }
}
