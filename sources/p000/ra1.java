package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ra1 extends x21 {
    /* JADX INFO: renamed from: a */
    static /* synthetic */ x21 m9486a(ra1 ra1Var, pf1 pf1Var, int i, EnumC2805ss enumC2805ss, int i2) {
        fa0 fa0Var = pf1Var;
        if ((i2 & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            enumC2805ss = EnumC2805ss.f15665a;
        }
        return ra1Var.mo3321b(fa0Var, i, enumC2805ss);
    }

    /* JADX INFO: renamed from: b */
    x21 mo3321b(fa0 fa0Var, int i, EnumC2805ss enumC2805ss);
}
