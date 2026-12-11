package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l94 extends z80 {

    /* JADX INFO: renamed from: a */
    public h94 f9744a;

    /* JADX INFO: renamed from: b */
    public v53 f9745b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9746c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ h94 f9747d;

    /* JADX INFO: renamed from: e */
    public int f9748e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l94(h94 h94Var, Continuation<? super l94> continuation) {
        super(continuation);
        this.f9747d = h94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9746c = obj;
        this.f9748e |= Integer.MIN_VALUE;
        return this.f9747d.mo1429a(null, this);
    }
}
