package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lm3 extends z80 {

    /* JADX INFO: renamed from: a */
    public jm3 f10084a;

    /* JADX INFO: renamed from: b */
    public im3 f10085b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10086c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ jm3 f10087d;

    /* JADX INFO: renamed from: e */
    public int f10088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm3(jm3 jm3Var, Continuation<? super lm3> continuation) {
        super(continuation);
        this.f10087d = jm3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10086c = obj;
        this.f10088e |= Integer.MIN_VALUE;
        jm3.C2373a c2373a = jm3.Companion;
        return this.f10087d.m6547d(null, this);
    }
}
