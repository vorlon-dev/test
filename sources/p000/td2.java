package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class td2 extends z80 {

    /* JADX INFO: renamed from: a */
    public sd2.C2788a f16040a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f16041b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sd2 f16042c;

    /* JADX INFO: renamed from: d */
    public int f16043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td2(sd2 sd2Var, Continuation<? super td2> continuation) {
        super(continuation);
        this.f16042c = sd2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f16041b = obj;
        this.f16043d |= Integer.MIN_VALUE;
        return this.f16042c.m9811a(null, this);
    }
}
