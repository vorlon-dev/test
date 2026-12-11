package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fx0 extends z80 {

    /* JADX INFO: renamed from: a */
    public ex0 f5435a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5436b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ex0 f5437c;

    /* JADX INFO: renamed from: d */
    public int f5438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx0(ex0 ex0Var, Continuation<? super fx0> continuation) {
        super(continuation);
        this.f5437c = ex0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5436b = obj;
        this.f5438d |= Integer.MIN_VALUE;
        return ex0.m3476a(this.f5437c, null, this);
    }
}
