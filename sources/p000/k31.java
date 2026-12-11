package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k31 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f8923a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f8924b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ l31 f8925c;

    /* JADX INFO: renamed from: d */
    public int f8926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k31(l31 l31Var, Continuation continuation) {
        super(continuation);
        this.f8925c = l31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8924b = obj;
        this.f8926d |= Integer.MIN_VALUE;
        return this.f8925c.emit(null, this);
    }
}
