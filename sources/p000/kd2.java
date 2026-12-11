package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kd2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gc2 f9111a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd2(gc2 gc2Var) {
        super(1);
        this.f9111a = gc2Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        gc2 gc2Var = (gc2) obj;
        gc2Var.getClass();
        gc2 gc2Var2 = gc2.NONE;
        gc2 gc2Var3 = this.f9111a;
        return Boolean.valueOf(gc2Var3 != gc2Var2 && gc2Var.compareTo(gc2Var3) <= 0);
    }
}
