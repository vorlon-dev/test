package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p34 extends z80 {

    /* JADX INFO: renamed from: a */
    public fr2 f13112a;

    /* JADX INFO: renamed from: b */
    public boolean f13113b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f13114c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ r34 f13115d;

    /* JADX INFO: renamed from: e */
    public int f13116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p34(r34 r34Var, z80 z80Var) {
        super(z80Var);
        this.f13115d = r34Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13114c = obj;
        this.f13116e |= Integer.MIN_VALUE;
        return this.f13115d.mo6642c(null, this);
    }
}
