package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h73 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f6407a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i73 f6408b;

    /* JADX INFO: renamed from: c */
    public int f6409c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h73(i73 i73Var, Continuation<? super h73> continuation) {
        super(continuation);
        this.f6408b = i73Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6407a = obj;
        this.f6409c |= Integer.MIN_VALUE;
        return this.f6408b.m4835a(null, null, null, null, null, null, this);
    }
}
