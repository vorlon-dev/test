package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r33 extends z80 {

    /* JADX INFO: renamed from: a */
    public q33 f14551a;

    /* JADX INFO: renamed from: b */
    public oc2 f14552b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14553c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ q33 f14554d;

    /* JADX INFO: renamed from: e */
    public int f14555e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r33(q33 q33Var, Continuation<? super r33> continuation) {
        super(continuation);
        this.f14554d = q33Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14553c = obj;
        this.f14555e |= Integer.MIN_VALUE;
        return q33.m9027b(this.f14554d, this);
    }
}
