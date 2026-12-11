package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pt1 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13664a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qt1 f13665b;

    /* JADX INFO: renamed from: c */
    public int f13666c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt1(qt1 qt1Var, Continuation<? super pt1> continuation) {
        super(continuation);
        this.f13665b = qt1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13664a = obj;
        this.f13666c |= Integer.MIN_VALUE;
        return this.f13665b.mo4560b(this);
    }
}
