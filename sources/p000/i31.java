package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f6939a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ j31 f6940b;

    /* JADX INFO: renamed from: c */
    public int f6941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i31(j31 j31Var, Continuation continuation) {
        super(continuation);
        this.f6940b = j31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6939a = obj;
        this.f6941c |= Integer.MIN_VALUE;
        return this.f6940b.emit(null, this);
    }
}
