package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k73 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f8991a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r73 f8992b;

    /* JADX INFO: renamed from: c */
    public int f8993c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k73(r73 r73Var, Continuation<? super k73> continuation) {
        super(continuation);
        this.f8992b = r73Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8991a = obj;
        this.f8993c |= Integer.MIN_VALUE;
        return this.f8992b.m9472b(null, null, this);
    }
}
