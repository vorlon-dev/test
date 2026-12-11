package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j14 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f8109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ k14 f8110b;

    /* JADX INFO: renamed from: c */
    public int f8111c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j14(k14 k14Var, z80 z80Var) {
        super(z80Var);
        this.f8110b = k14Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8109a = obj;
        this.f8111c |= Integer.MIN_VALUE;
        return this.f8110b.m6653a(null, this);
    }
}
