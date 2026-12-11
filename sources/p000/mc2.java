package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mc2 extends z80 {

    /* JADX INFO: renamed from: a */
    public nc2 f10478a;

    /* JADX INFO: renamed from: b */
    public ic2 f10479b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10480c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ nc2 f10481d;

    /* JADX INFO: renamed from: e */
    public int f10482e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc2(nc2 nc2Var, Continuation<? super mc2> continuation) {
        super(continuation);
        this.f10481d = nc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10480c = obj;
        this.f10482e |= Integer.MIN_VALUE;
        return this.f10481d.mo4970a(null, this);
    }
}
