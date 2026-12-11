package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n84 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f11031a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p84 f11032b;

    /* JADX INFO: renamed from: c */
    public int f11033c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n84(p84 p84Var, Continuation<? super n84> continuation) {
        super(continuation);
        this.f11032b = p84Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11031a = obj;
        this.f11033c |= Integer.MIN_VALUE;
        return this.f11032b.m8801d(null, null, null, null, null, this);
    }
}
