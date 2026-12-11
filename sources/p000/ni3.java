package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ni3 extends z80 {

    /* JADX INFO: renamed from: a */
    public mi3 f11175a;

    /* JADX INFO: renamed from: b */
    public int f11176b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11177c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ mi3 f11178d;

    /* JADX INFO: renamed from: e */
    public int f11179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni3(mi3 mi3Var, Continuation<? super ni3> continuation) {
        super(continuation);
        this.f11178d = mi3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11177c = obj;
        this.f11179e |= Integer.MIN_VALUE;
        mi3.C2524a c2524a = mi3.Companion;
        return this.f11178d.m7505c(null, 0, this);
    }
}
