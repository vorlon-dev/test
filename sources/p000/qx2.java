package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qx2 extends z80 {

    /* JADX INFO: renamed from: a */
    public sx2 f14439a;

    /* JADX INFO: renamed from: b */
    public int f14440b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14441c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ sx2 f14442d;

    /* JADX INFO: renamed from: e */
    public int f14443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx2(sx2 sx2Var, Continuation<? super qx2> continuation) {
        super(continuation);
        this.f14442d = sx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14441c = obj;
        this.f14443e |= Integer.MIN_VALUE;
        return this.f14442d.m9919a(0, this);
    }
}
