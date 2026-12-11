package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class du1 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f3906a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ut1 f3907b;

    /* JADX INFO: renamed from: c */
    public int f3908c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du1(ut1 ut1Var, Continuation<? super du1> continuation) {
        super(continuation);
        this.f3907b = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3906a = obj;
        this.f3908c |= Integer.MIN_VALUE;
        ut1.C2886a c2886a = ut1.Companion;
        return this.f3907b.m10437j(null, null, null, null, null, this);
    }
}
