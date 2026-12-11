package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fe2 extends o52 implements da1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ce2 f4969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ be2 f4970b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe2(ce2 ce2Var, be2 be2Var) {
        super(3);
        this.f4969a = ce2Var;
        this.f4970b = be2Var;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        g94 g94Var = (g94) obj;
        String str = (String) obj2;
        e94 e94Var = (e94) obj3;
        g94Var.getClass();
        str.getClass();
        ce2.C0520a c0520a = ce2.Companion;
        ce2 ce2Var = this.f4969a;
        ce2Var.getClass();
        Boolean boolM1932f = ce2.m1932f(g94Var, this.f4970b);
        Integer numValueOf = null;
        if (e94Var == null) {
            if (nz1.m7903b(boolM1932f, Boolean.TRUE)) {
                numValueOf = Integer.valueOf(o94.SUBSCRIBED.m8012b());
            } else if (nz1.m7903b(boolM1932f, Boolean.FALSE)) {
                numValueOf = Integer.valueOf(o94.UNSUBSCRIBE.m8012b());
            } else if (boolM1932f != null) {
                C0522cg.m1945e();
                return null;
            }
            return ce2Var.m1936h(g94Var, str, boolM1932f, numValueOf, null);
        }
        if (boolM1932f == null) {
            return null;
        }
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "LoginUserOperationExecutor: profile status " + boolM1932f + " overrides a grouped " + g94Var + " subscription", null);
        wd2 wd2Var = wd2.f18242a;
        boolean zBooleanValue = boolM1932f.booleanValue();
        wd2Var.getClass();
        return new e94(e94Var.f4161a, e94Var.f4162b, e94Var.f4163c, boolM1932f, Integer.valueOf((zBooleanValue ? o94.SUBSCRIBED : o94.UNSUBSCRIBE).m8012b()), e94Var.f4166f, e94Var.f4167g, e94Var.f4168h, e94Var.f4169i, e94Var.f4170j, e94Var.f4171k, e94Var.f4172l);
    }
}
