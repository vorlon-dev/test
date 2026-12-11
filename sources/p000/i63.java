package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i63 extends z80 {

    /* JADX INFO: renamed from: a */
    public z53 f6988a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f6989b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ z53 f6990c;

    /* JADX INFO: renamed from: d */
    public int f6991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i63(z53 z53Var, Continuation<? super i63> continuation) {
        super(continuation);
        this.f6990c = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6989b = obj;
        this.f6991d |= Integer.MIN_VALUE;
        return z53.m11883a(this.f6990c, this);
    }
}
