package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jm2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gm2 f8557a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f8558b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm2(gm2 gm2Var, String str) {
        super(1);
        this.f8557a = gm2Var;
        this.f8558b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        pm1 pm1Var = (pm1) obj;
        pm1Var.getClass();
        pm1Var.mo236b(this.f8557a, this.f8558b);
        return Unit.INSTANCE;
    }
}
