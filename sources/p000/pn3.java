package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pn3 extends z80 {

    /* JADX INFO: renamed from: a */
    public dr2 f13549a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13550b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qn3 f13551c;

    /* JADX INFO: renamed from: d */
    public int f13552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn3(qn3 qn3Var, z80 z80Var) {
        super(z80Var);
        this.f13551c = qn3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13550b = obj;
        this.f13552d |= Integer.MIN_VALUE;
        return this.f13551c.mo4760d(this);
    }
}
