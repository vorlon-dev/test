package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mx0 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qx0 f10854a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uw0 f10855b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx0(qx0 qx0Var, uw0 uw0Var) {
        super(0);
        this.f10854a = qx0Var;
        this.f10855b = uw0Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        Boolean bool = (Boolean) this.f10854a.f14432b.get(this.f10855b);
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
