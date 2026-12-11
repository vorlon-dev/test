package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vu1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f17865a;

    /* JADX INFO: renamed from: b */
    public at1 f17866b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f17867c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f17868d;

    /* JADX INFO: renamed from: e */
    public int f17869e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu1(uu1 uu1Var, Continuation<? super vu1> continuation) {
        super(continuation);
        this.f17868d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17867c = obj;
        this.f17869e |= Integer.MIN_VALUE;
        return this.f17868d.m10451F(null, false, this);
    }
}
