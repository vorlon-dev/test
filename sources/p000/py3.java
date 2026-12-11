package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class py3 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13761a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qy3 f13762b;

    /* JADX INFO: renamed from: c */
    public int f13763c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py3(qy3 qy3Var, z80 z80Var) {
        super(z80Var);
        this.f13762b = qy3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13761a = obj;
        this.f13763c |= Integer.MIN_VALUE;
        return qy3.m9419a(this.f13762b, this);
    }
}
