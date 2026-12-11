package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mu1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f10799a;

    /* JADX INFO: renamed from: b */
    public yr3 f10800b;

    /* JADX INFO: renamed from: c */
    public String f10801c;

    /* JADX INFO: renamed from: d */
    public String f10802d;

    /* JADX INFO: renamed from: e */
    public fr2 f10803e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f10804f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ uu1 f10805v;

    /* JADX INFO: renamed from: w */
    public int f10806w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu1(uu1 uu1Var, Continuation<? super mu1> continuation) {
        super(continuation);
        this.f10805v = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10804f = obj;
        this.f10806w |= Integer.MIN_VALUE;
        return uu1.m10442u(this.f10805v, null, this);
    }
}
