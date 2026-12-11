package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nb2 extends z80 {

    /* JADX INFO: renamed from: a */
    public sb2 f11081a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f11082b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sb2 f11083c;

    /* JADX INFO: renamed from: d */
    public int f11084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb2(sb2 sb2Var, Continuation<? super nb2> continuation) {
        super(continuation);
        this.f11083c = sb2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11082b = obj;
        this.f11084d |= Integer.MIN_VALUE;
        return this.f11083c.m9799a(this);
    }
}
