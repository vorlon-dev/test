package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qq1 extends z80 {

    /* JADX INFO: renamed from: a */
    public oq1 f14329a;

    /* JADX INFO: renamed from: b */
    public v53 f14330b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14331c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ oq1 f14332d;

    /* JADX INFO: renamed from: e */
    public int f14333e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq1(oq1 oq1Var, Continuation<? super qq1> continuation) {
        super(continuation);
        this.f14332d = oq1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14331c = obj;
        this.f14333e |= Integer.MIN_VALUE;
        return this.f14332d.mo1429a(null, this);
    }
}
