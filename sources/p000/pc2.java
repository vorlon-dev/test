package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pc2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13327a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oc2 f13328b;

    /* JADX INFO: renamed from: c */
    public int f13329c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc2(oc2 oc2Var, Continuation<? super pc2> continuation) {
        super(continuation);
        this.f13328b = oc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13327a = obj;
        this.f13329c |= Integer.MIN_VALUE;
        return oc2.m8028b(this.f13328b, null, this);
    }
}
