package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jl4 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ll4 f8547a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl4(ll4 ll4Var) {
        super(1);
        this.f8547a = ll4Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        op1 op1Var = (op1) obj;
        op1Var.getClass();
        ((uu1) op1Var).m10452G(this.f8547a.getKey());
        return Unit.INSTANCE;
    }
}
