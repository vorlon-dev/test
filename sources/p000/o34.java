package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o34 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f11574a;

    /* JADX INFO: renamed from: b */
    public fr2 f11575b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11576c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ r34 f11577d;

    /* JADX INFO: renamed from: e */
    public int f11578e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o34(r34 r34Var, z80 z80Var) {
        super(z80Var);
        this.f11577d = r34Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11576c = obj;
        this.f11578e |= Integer.MIN_VALUE;
        return this.f11577d.mo6644e(null, this);
    }
}
