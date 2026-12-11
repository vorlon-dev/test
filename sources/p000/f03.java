package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f03 extends z80 {

    /* JADX INFO: renamed from: a */
    public int f4714a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f4715b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ d03 f4716c;

    /* JADX INFO: renamed from: d */
    public int f4717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f03(d03 d03Var, Continuation<? super f03> continuation) {
        super(continuation);
        this.f4716c = d03Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4715b = obj;
        this.f4717d |= Integer.MIN_VALUE;
        return this.f4716c.m2842c(null, null, 0, this);
    }
}
