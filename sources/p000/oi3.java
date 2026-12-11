package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oi3 extends z80 {

    /* JADX INFO: renamed from: a */
    public mi3 f11846a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f11847b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mi3 f11848c;

    /* JADX INFO: renamed from: d */
    public int f11849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi3(mi3 mi3Var, Continuation<? super oi3> continuation) {
        super(continuation);
        this.f11848c = mi3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11847b = obj;
        this.f11849d |= Integer.MIN_VALUE;
        mi3.C2524a c2524a = mi3.Companion;
        return this.f11848c.m7507e(null, this);
    }
}
