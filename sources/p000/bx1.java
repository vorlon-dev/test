package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bx1 extends z80 {

    /* JADX INFO: renamed from: a */
    public int f1813a;

    /* JADX INFO: renamed from: b */
    public int f1814b;

    /* JADX INFO: renamed from: c */
    public long f1815c;

    /* JADX INFO: renamed from: d */
    public long f1816d;

    /* JADX INFO: renamed from: e */
    public double f1817e;

    /* JADX INFO: renamed from: f */
    public n91 f1818f;

    /* JADX INFO: renamed from: v */
    public /* synthetic */ Object f1819v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ cx1 f1820w;

    /* JADX INFO: renamed from: x */
    public int f1821x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx1(cx1 cx1Var, z80 z80Var) {
        super(z80Var);
        this.f1820w = cx1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1819v = obj;
        this.f1821x |= Integer.MIN_VALUE;
        return this.f1820w.m2827d(0, 0L, 0.0d, null, this);
    }
}
