package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pu4 extends z80 {

    /* JADX INFO: renamed from: a */
    public ju4 f13694a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13695b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ju4 f13696c;

    /* JADX INFO: renamed from: d */
    public int f13697d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu4(ju4 ju4Var, Continuation<? super pu4> continuation) {
        super(continuation);
        this.f13696c = ju4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13695b = obj;
        this.f13697d |= Integer.MIN_VALUE;
        return this.f13696c.m6593d(this);
    }
}
