package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t03 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o03 f15785b;

    /* JADX INFO: renamed from: c */
    public int f15786c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t03(o03 o03Var, Continuation<? super t03> continuation) {
        super(continuation);
        this.f15785b = o03Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15784a = obj;
        this.f15786c |= Integer.MIN_VALUE;
        return this.f15785b.mo2003b(false, this);
    }
}
