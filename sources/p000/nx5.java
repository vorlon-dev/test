package p000;

import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nx5 extends jy5 {

    /* JADX INFO: renamed from: j */
    public final cx5 f11447j;

    /* JADX INFO: renamed from: k */
    public final e75 f11448k;

    /* JADX INFO: renamed from: l */
    public final e75 f11449l;

    /* JADX INFO: renamed from: m */
    public final Integer f11450m;

    public nx5(cx5 cx5Var, e75 e75Var, e75 e75Var2, Integer num) {
        this.f11447j = cx5Var;
        this.f11448k = e75Var;
        this.f11449l = e75Var2;
        this.f11450m = num;
    }

    /* JADX INFO: renamed from: E0 */
    public static nx5 m7891E0(cx5 cx5Var, e75 e75Var, Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        e75 e75VarM1836b;
        qo5 qo5Var = cx5Var.f3313d;
        qo5 qo5Var2 = qo5.f14285D;
        if (!qo5Var.equals(qo5Var2) && num == null) {
            throw new GeneralSecurityException(n32.m7633i("'idRequirement' must be non-null for ", String.valueOf(qo5Var), " variant."));
        }
        if (qo5Var == qo5Var2 && num != null) {
            nl5.m7797e("'idRequirement' must be null for NO_PREFIX variant.");
            return null;
        }
        bx5 bx5Var = cx5Var.f3310a;
        int length = e75Var.f4142a.length;
        String str = "Encoded public key byte length for " + String.valueOf(bx5Var) + " must be %d, not " + length;
        bx5 bx5Var2 = bx5.f1849f;
        bx5 bx5Var3 = bx5.f1848e;
        bx5 bx5Var4 = bx5.f1847d;
        if (bx5Var == bx5Var4) {
            if (length != 65) {
                throw new GeneralSecurityException(String.format(str, 65));
            }
        } else if (bx5Var == bx5Var3) {
            if (length != 97) {
                throw new GeneralSecurityException(String.format(str, 97));
            }
        } else if (bx5Var == bx5Var2) {
            if (length != 133) {
                throw new GeneralSecurityException(String.format(str, 133));
            }
        } else if (bx5Var == bx5.f1850g) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (bx5Var != bx5.f1851h) {
                throw new GeneralSecurityException("Unable to validate public key length for ".concat(String.valueOf(bx5Var)));
            }
            if (length != 1216) {
                throw new GeneralSecurityException(String.format(str, 1216));
            }
        }
        if (bx5Var == bx5Var4 || bx5Var == bx5Var3 || bx5Var == bx5Var2) {
            if (bx5Var == bx5Var4) {
                curve = s16.f15128a.getCurve();
            } else if (bx5Var == bx5Var3) {
                curve = s16.f15129b.getCurve();
            } else {
                if (bx5Var != bx5Var2) {
                    C0522cg.m1952l("Unable to determine NIST curve type for ".concat(String.valueOf(bx5Var)));
                    return null;
                }
                curve = s16.f15130c.getCurve();
            }
            s16.m9723g(pd6.m8852Y(curve, ug6.f17012a, e75Var.m3329b()), curve);
        }
        if (qo5Var == qo5Var2) {
            e75VarM1836b = c46.f2050a;
        } else {
            if (num == null) {
                C0522cg.m1953m("idRequirement must be non-null for HpkeParameters.Variant ".concat(String.valueOf(qo5Var)));
                return null;
            }
            if (qo5Var == qo5.f14284C) {
                e75VarM1836b = c46.m1835a(num.intValue());
            } else {
                if (qo5Var != qo5.f14283B) {
                    C0522cg.m1953m("Unknown HpkeParameters.Variant: ".concat(String.valueOf(qo5Var)));
                    return null;
                }
                e75VarM1836b = c46.m1836b(num.intValue());
            }
        }
        return new nx5(cx5Var, e75Var, e75VarM1836b, num);
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return this.f11450m;
    }

    @Override // p000.jy5
    /* JADX INFO: renamed from: D0 */
    public final e75 mo3236D0() {
        return this.f11449l;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f11447j;
    }
}
