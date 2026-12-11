package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class im2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fm2 f7307a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f7308b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im2(fm2 fm2Var, String str) {
        super(1);
        this.f7307a = fm2Var;
        this.f7308b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        pm1 pm1Var = (pm1) obj;
        pm1Var.getClass();
        pm1Var.mo245p(this.f7307a, this.f7308b);
        return Unit.INSTANCE;
    }
}
