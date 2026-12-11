package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class aj3 extends z80 {

    /* JADX INFO: renamed from: a */
    public bm3 f391a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f392b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zi3 f393c;

    /* JADX INFO: renamed from: d */
    public int f394d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj3(zi3 zi3Var, Continuation<? super aj3> continuation) {
        super(continuation);
        this.f393c = zi3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f392b = obj;
        this.f394d |= Integer.MIN_VALUE;
        zi3.C3093a c3093a = zi3.Companion;
        return this.f393c.m11995c(null, this);
    }
}
