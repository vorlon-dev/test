package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yv2 f3282a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3283b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lw2 f3284c;

    /* JADX INFO: renamed from: d */
    public int f3285d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw2(lw2 lw2Var, Continuation<? super cw2> continuation) {
        super(continuation);
        this.f3284c = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3283b = obj;
        this.f3285d |= Integer.MIN_VALUE;
        return this.f3284c.m7312c(null, this);
    }
}
