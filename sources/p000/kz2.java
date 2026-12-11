package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kz2 extends z80 {

    /* JADX INFO: renamed from: a */
    public bm3 f9551a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9552b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f9553c;

    /* JADX INFO: renamed from: d */
    public int f9554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz2(yy2 yy2Var, Continuation<? super kz2> continuation) {
        super(continuation);
        this.f9553c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9552b = obj;
        this.f9554d |= Integer.MIN_VALUE;
        return this.f9553c.m11810d(null, this);
    }
}
