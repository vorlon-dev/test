package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zf0 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f20472a;

    /* JADX INFO: renamed from: b */
    public Object f20473b;

    /* JADX INFO: renamed from: c */
    public Object f20474c;

    /* JADX INFO: renamed from: d */
    public bm3 f20475d;

    /* JADX INFO: renamed from: e */
    public tg0 f20476e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f20477f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ag0 f20478v;

    /* JADX INFO: renamed from: w */
    public int f20479w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf0(ag0 ag0Var, z80 z80Var) {
        super(z80Var);
        this.f20478v = ag0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20477f = obj;
        this.f20479w |= Integer.MIN_VALUE;
        return this.f20478v.m349a(null, this);
    }
}
