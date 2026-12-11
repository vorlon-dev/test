package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wd1 extends z80 {

    /* JADX INFO: renamed from: a */
    public pd1 f18237a;

    /* JADX INFO: renamed from: b */
    public fr2 f18238b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f18239c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ pd1 f18240d;

    /* JADX INFO: renamed from: e */
    public int f18241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd1(pd1 pd1Var, Continuation<? super wd1> continuation) {
        super(continuation);
        this.f18240d = pd1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f18239c = obj;
        this.f18241e |= Integer.MIN_VALUE;
        return this.f18240d.m8831b(this);
    }
}
