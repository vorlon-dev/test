package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xd0 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f18907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yd0 f18908b;

    /* JADX INFO: renamed from: c */
    public int f18909c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd0(yd0 yd0Var, Continuation<? super xd0> continuation) {
        super(continuation);
        this.f18908b = yd0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f18907a = obj;
        this.f18909c |= Integer.MIN_VALUE;
        return this.f18908b.m11589a(null, null, null, 0L, null, null, null, null, this);
    }
}
