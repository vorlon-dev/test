package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n73 extends z80 {

    /* JADX INFO: renamed from: a */
    public r73 f11008a;

    /* JADX INFO: renamed from: b */
    public g73 f11009b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11010c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ r73 f11011d;

    /* JADX INFO: renamed from: e */
    public int f11012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n73(r73 r73Var, Continuation<? super n73> continuation) {
        super(continuation);
        this.f11011d = r73Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11010c = obj;
        this.f11012e |= Integer.MIN_VALUE;
        return this.f11011d.m9475g(null, this);
    }
}
