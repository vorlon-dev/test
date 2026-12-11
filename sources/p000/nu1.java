package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nu1 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ uu1 f11399a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu1(uu1 uu1Var) {
        super(0);
        this.f11399a = uu1Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        uu1 uu1Var = this.f11399a;
        mp1 mp1Var = uu1Var.f17216G;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zy3 zy3Var = ((kz3) uu1Var.f17238b).f9559e;
        return Long.valueOf(jCurrentTimeMillis - (zy3Var != null ? zy3Var.getStartTime() : System.currentTimeMillis()));
    }
}
