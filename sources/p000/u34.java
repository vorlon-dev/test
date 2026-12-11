package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u34 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fm2 f16748a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f16749b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u34(fm2 fm2Var, String str) {
        super(1);
        this.f16748a = fm2Var;
        this.f16749b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        ep1 ep1Var = (ep1) obj;
        ep1Var.getClass();
        ep1Var.mo3434p(this.f16748a, this.f16749b);
        return Unit.INSTANCE;
    }
}
