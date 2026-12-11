package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zw0 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f20781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yw0 f20782b;

    /* JADX INFO: renamed from: c */
    public int f20783c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw0(yw0 yw0Var, Continuation<? super zw0> continuation) {
        super(continuation);
        this.f20782b = yw0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20781a = obj;
        this.f20783c |= Integer.MIN_VALUE;
        return this.f20782b.m11797a(null, null, null, this);
    }
}
