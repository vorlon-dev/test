package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gu1 extends z80 {

    /* JADX INFO: renamed from: a */
    public ut1 f6137a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f6138b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ut1 f6139c;

    /* JADX INFO: renamed from: d */
    public int f6140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ut1 ut1Var, Continuation<? super gu1> continuation) {
        super(continuation);
        this.f6139c = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6138b = obj;
        this.f6140d |= Integer.MIN_VALUE;
        return ut1.m10428a(this.f6139c, this);
    }
}
