package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public boolean f10563a;

    /* JADX INFO: renamed from: b */
    public b64 f10564b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10565c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ tg0 f10566d;

    /* JADX INFO: renamed from: e */
    public int f10567e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg0(tg0 tg0Var, Continuation continuation) {
        super(continuation);
        this.f10566d = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10565c = obj;
        this.f10567e |= Integer.MIN_VALUE;
        return tg0.m10018f(this.f10566d, false, this);
    }
}
