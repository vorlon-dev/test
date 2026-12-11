package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public e40 f8419a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f8420b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tg0 f8421c;

    /* JADX INFO: renamed from: d */
    public int f8422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg0(tg0 tg0Var, z80 z80Var) {
        super(z80Var);
        this.f8421c = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8420b = obj;
        this.f8422d |= Integer.MIN_VALUE;
        return tg0.m10015c(this.f8421c, null, this);
    }
}
