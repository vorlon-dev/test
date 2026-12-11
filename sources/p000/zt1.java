package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zt1 extends z80 {

    /* JADX INFO: renamed from: a */
    public ut1 f20737a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f20738b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ut1 f20739c;

    /* JADX INFO: renamed from: d */
    public int f20740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(ut1 ut1Var, Continuation<? super zt1> continuation) {
        super(continuation);
        this.f20739c = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20738b = obj;
        this.f20740d |= Integer.MIN_VALUE;
        ut1.C2886a c2886a = ut1.Companion;
        return this.f20739c.m10434g(this);
    }
}
