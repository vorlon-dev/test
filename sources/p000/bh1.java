package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bh1 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f1538a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f1539b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ xg1 f1540c;

    /* JADX INFO: renamed from: d */
    public int f1541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(xg1 xg1Var, Continuation<? super bh1> continuation) {
        super(continuation);
        this.f1540c = xg1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1539b = obj;
        this.f1541d |= Integer.MIN_VALUE;
        return this.f1540c.mo1571c(this);
    }
}
