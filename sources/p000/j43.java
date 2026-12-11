package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j43 extends z80 {

    /* JADX INFO: renamed from: a */
    public f43 f8150a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f8151b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f43 f8152c;

    /* JADX INFO: renamed from: d */
    public int f8153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j43(f43 f43Var, Continuation<? super j43> continuation) {
        super(continuation);
        this.f8152c = f43Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8151b = obj;
        this.f8153d |= Integer.MIN_VALUE;
        return this.f8152c.m3533h(null, this);
    }
}
