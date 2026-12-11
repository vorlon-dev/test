package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qr5 extends co5 {

    /* JADX INFO: renamed from: j */
    public final wr5 f14360j;

    /* JADX INFO: renamed from: k */
    public final v45 f14361k;

    /* JADX INFO: renamed from: l */
    public final e75 f14362l;

    /* JADX INFO: renamed from: m */
    public final Integer f14363m;

    public qr5(wr5 wr5Var, v45 v45Var, e75 e75Var, Integer num) {
        this.f14360j = wr5Var;
        this.f14361k = v45Var;
        this.f14362l = e75Var;
        this.f14363m = num;
    }

    /* JADX INFO: renamed from: E0 */
    public static qr5 m9324E0(ll5 ll5Var, v45 v45Var, Integer num) throws GeneralSecurityException {
        e75 e75VarM1836b;
        e75 e75Var = (e75) v45Var.f17465b;
        ll5 ll5Var2 = ll5.f10050B;
        if (ll5Var != ll5Var2 && num == null) {
            throw new GeneralSecurityException(n32.m7633i("For given Variant ", String.valueOf(ll5Var), " the value of idRequirement must be non-null"));
        }
        if (ll5Var == ll5Var2 && num != null) {
            nl5.m7797e("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (e75Var.f4142a.length != 32) {
            throw new GeneralSecurityException(n32.m7629e(e75Var.f4142a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        wr5 wr5Var = new wr5(ll5Var);
        if (ll5Var == ll5Var2) {
            e75VarM1836b = c46.f2050a;
        } else if (ll5Var == ll5.f10049A) {
            e75VarM1836b = c46.m1835a(num.intValue());
        } else {
            if (ll5Var != ll5.f10063z) {
                C0522cg.m1953m("Unknown Variant: ".concat(String.valueOf(ll5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(num.intValue());
        }
        return new qr5(wr5Var, v45Var, e75VarM1836b, num);
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return this.f14363m;
    }

    @Override // p000.co5
    /* JADX INFO: renamed from: D0 */
    public final e75 mo2022D0() {
        return this.f14362l;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f14360j;
    }
}
