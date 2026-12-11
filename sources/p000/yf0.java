package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yf0 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f19637a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ by3 f19638b;

    /* JADX INFO: renamed from: c */
    public int f19639c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf0(by3 by3Var, z80 z80Var) {
        super(z80Var);
        this.f19638b = by3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f19637a = obj;
        this.f19639c |= Integer.MIN_VALUE;
        return this.f19638b.m1690e(this);
    }
}
