package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mn2 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f10703a;

    /* JADX INFO: renamed from: b */
    public Object f10704b;

    /* JADX INFO: renamed from: c */
    public AutoCloseable f10705c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f10706d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ on2 f10707e;

    /* JADX INFO: renamed from: f */
    public int f10708f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(on2 on2Var, z80 z80Var) {
        super(z80Var);
        this.f10707e = on2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10706d = obj;
        this.f10708f |= Integer.MIN_VALUE;
        return this.f10707e.mo6644e(null, this);
    }
}
