package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pz3 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qz3 f13782b;

    /* JADX INFO: renamed from: c */
    public int f13783c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz3(qz3 qz3Var, z80 z80Var) {
        super(z80Var);
        this.f13782b = qz3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13781a = obj;
        this.f13783c |= Integer.MIN_VALUE;
        return this.f13782b.m9432b(this);
    }
}
