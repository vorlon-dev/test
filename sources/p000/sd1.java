package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sd1 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f15368a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15369b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ pd1 f15370c;

    /* JADX INFO: renamed from: d */
    public int f15371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd1(pd1 pd1Var, Continuation<? super sd1> continuation) {
        super(continuation);
        this.f15370c = pd1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15369b = obj;
        this.f15371d |= Integer.MIN_VALUE;
        return this.f15370c.mo1571c(this);
    }
}
