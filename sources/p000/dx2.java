package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dx2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f3945a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3946b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bx2 f3947c;

    /* JADX INFO: renamed from: d */
    public int f3948d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx2(bx2 bx2Var, Continuation<? super dx2> continuation) {
        super(continuation);
        this.f3947c = bx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3946b = obj;
        this.f3948d |= Integer.MIN_VALUE;
        return this.f3947c.m1672b(null, null, this);
    }
}
