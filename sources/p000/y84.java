package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y84 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hp1 f19477a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gm2 f19478b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y84(hp1 hp1Var, gm2 gm2Var) {
        super(1);
        this.f19477a = hp1Var;
        this.f19478b = gm2Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        jp1 jp1Var = (jp1) obj;
        jp1Var.getClass();
        jp1Var.mo4967h(this.f19477a, this.f19478b);
        return Unit.INSTANCE;
    }
}
