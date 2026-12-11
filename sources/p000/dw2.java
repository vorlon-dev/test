package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public lw2 f3932a;

    /* JADX INFO: renamed from: b */
    public yv2 f3933b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f3934c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ lw2 f3935d;

    /* JADX INFO: renamed from: e */
    public int f3936e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw2(lw2 lw2Var, Continuation<? super dw2> continuation) {
        super(continuation);
        this.f3935d = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3934c = obj;
        this.f3936e |= Integer.MIN_VALUE;
        return this.f3935d.m7313d(null, false, null, this);
    }
}
