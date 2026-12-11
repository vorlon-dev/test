package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gt1 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f6123a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ht1 f6124b;

    /* JADX INFO: renamed from: c */
    public int f6125c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(ht1 ht1Var, Continuation<? super gt1> continuation) {
        super(continuation);
        this.f6124b = ht1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6123a = obj;
        this.f6125c |= Integer.MIN_VALUE;
        return this.f6124b.mo4560b(this);
    }
}
