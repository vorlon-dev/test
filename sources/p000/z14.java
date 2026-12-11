package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z14 extends z80 {

    /* JADX INFO: renamed from: a */
    public String f20209a;

    /* JADX INFO: renamed from: b */
    public x14 f20210b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f20211c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ a24 f20212d;

    /* JADX INFO: renamed from: e */
    public int f20213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z14(a24 a24Var, Continuation continuation) {
        super(continuation);
        this.f20212d = a24Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20211c = obj;
        this.f20213e |= Integer.MIN_VALUE;
        return a24.m122a(this.f20212d, null, null, this);
    }
}
