package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hm2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fm2 f6703a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6704b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm2(fm2 fm2Var, String str) {
        super(1);
        this.f6703a = fm2Var;
        this.f6704b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        pm1 pm1Var = (pm1) obj;
        pm1Var.getClass();
        pm1Var.mo244o(this.f6703a, this.f6704b);
        return Unit.INSTANCE;
    }
}
