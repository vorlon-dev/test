package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xw0 extends z80 {

    /* JADX INFO: renamed from: a */
    public vw0 f19236a;

    /* JADX INFO: renamed from: b */
    public String f19237b;

    /* JADX INFO: renamed from: c */
    public String f19238c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f19239d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ vw0 f19240e;

    /* JADX INFO: renamed from: f */
    public int f19241f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw0(vw0 vw0Var, Continuation<? super xw0> continuation) {
        super(continuation);
        this.f19240e = vw0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f19239d = obj;
        this.f19241f |= Integer.MIN_VALUE;
        return this.f19240e.m10749a(null, this);
    }
}
