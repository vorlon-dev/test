package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gz0 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f6248a;

    /* JADX INFO: renamed from: b */
    public Object f6249b;

    /* JADX INFO: renamed from: c */
    public rz0 f6250c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f6251d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ hz0 f6252e;

    /* JADX INFO: renamed from: f */
    public int f6253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz0(hz0 hz0Var, z80 z80Var) {
        super(z80Var);
        this.f6252e = hz0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6251d = obj;
        this.f6253f |= Integer.MIN_VALUE;
        return this.f6252e.m4750b(null, this);
    }
}
