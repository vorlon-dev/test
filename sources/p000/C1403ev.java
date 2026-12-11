package p000;

/* JADX INFO: renamed from: ev */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1403ev extends z80 {

    /* JADX INFO: renamed from: a */
    public pg3 f4599a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f4600b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1455fv f4601c;

    /* JADX INFO: renamed from: d */
    public int f4602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403ev(C1455fv c1455fv, z80 z80Var) {
        super(z80Var);
        this.f4601c = c1455fv;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4600b = obj;
        this.f4602d |= Integer.MIN_VALUE;
        return this.f4601c.mo3948d(null, this);
    }
}
