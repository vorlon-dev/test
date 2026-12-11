package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fz0 extends z80 {

    /* JADX INFO: renamed from: a */
    public boolean f5466a;

    /* JADX INFO: renamed from: b */
    public cz0 f5467b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f5468c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ hz0 f5469d;

    /* JADX INFO: renamed from: e */
    public int f5470e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz0(hz0 hz0Var, z80 z80Var) {
        super(z80Var);
        this.f5469d = hz0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5468c = obj;
        this.f5470e |= Integer.MIN_VALUE;
        return this.f5469d.m4749a(null, this);
    }
}
