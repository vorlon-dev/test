package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nq5 extends co5 {

    /* JADX INFO: renamed from: j */
    public final mq5 f11310j;

    /* JADX INFO: renamed from: k */
    public final e75 f11311k;

    /* JADX INFO: renamed from: l */
    public final Integer f11312l;

    public nq5(mq5 mq5Var, e75 e75Var, Integer num) {
        this.f11310j = mq5Var;
        this.f11311k = e75Var;
        this.f11312l = num;
    }

    /* JADX INFO: renamed from: E0 */
    public static nq5 m7814E0(mq5 mq5Var, Integer num) throws GeneralSecurityException {
        e75 e75VarM1836b;
        po5 po5Var = mq5Var.f10742a;
        if (po5Var == po5.f13577y) {
            if (num != null) {
                nl5.m7797e("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            e75VarM1836b = c46.f2050a;
        } else {
            if (po5Var != po5.f13576x) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(po5Var)));
            }
            if (num == null) {
                nl5.m7797e("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            e75VarM1836b = c46.m1836b(num.intValue());
        }
        return new nq5(mq5Var, e75VarM1836b, num);
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return this.f11312l;
    }

    @Override // p000.co5
    /* JADX INFO: renamed from: D0 */
    public final e75 mo2022D0() {
        return this.f11311k;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f11310j;
    }
}
