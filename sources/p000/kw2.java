package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public lw2 f9499a;

    /* JADX INFO: renamed from: b */
    public yv2 f9500b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9501c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ lw2 f9502d;

    /* JADX INFO: renamed from: e */
    public int f9503e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw2(lw2 lw2Var, Continuation<? super kw2> continuation) {
        super(continuation);
        this.f9502d = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9501c = obj;
        this.f9503e |= Integer.MIN_VALUE;
        return this.f9502d.m7316g(null, this);
    }
}
