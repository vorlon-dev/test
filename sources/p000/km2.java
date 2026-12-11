package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class km2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fm2 f9343a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f9344b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km2(fm2 fm2Var, String str) {
        super(1);
        this.f9343a = fm2Var;
        this.f9344b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        pm1 pm1Var = (pm1) obj;
        pm1Var.getClass();
        pm1Var.mo245p(this.f9343a, this.f9344b);
        return Unit.INSTANCE;
    }
}
