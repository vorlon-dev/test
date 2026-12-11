package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class os1 extends z80 {

    /* JADX INFO: renamed from: a */
    public qs1 f12886a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f12887b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qs1 f12888c;

    /* JADX INFO: renamed from: d */
    public int f12889d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(qs1 qs1Var, Continuation<? super os1> continuation) {
        super(continuation);
        this.f12888c = qs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f12887b = obj;
        this.f12889d |= Integer.MIN_VALUE;
        return this.f12888c.m9359l(null, null, null, null, null, this);
    }
}
