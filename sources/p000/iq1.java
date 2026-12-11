package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iq1 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f7471a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ kq1 f7472b;

    /* JADX INFO: renamed from: c */
    public int f7473c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq1(kq1 kq1Var, Continuation<? super iq1> continuation) {
        super(continuation);
        this.f7472b = kq1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f7471a = obj;
        this.f7473c |= Integer.MIN_VALUE;
        return this.f7472b.m6901a(null, null, null, null, null, this);
    }
}
