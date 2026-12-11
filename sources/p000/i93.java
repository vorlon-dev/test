package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i93 extends z80 {

    /* JADX INFO: renamed from: a */
    public r93 f7070a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f7071b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ r93 f7072c;

    /* JADX INFO: renamed from: d */
    public int f7073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i93(r93 r93Var, Continuation<? super i93> continuation) {
        super(continuation);
        this.f7072c = r93Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f7071b = obj;
        this.f7073d |= Integer.MIN_VALUE;
        return this.f7072c.m9481a(null, null, this);
    }
}
