package p000;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dx5 extends jy5 {

    /* JADX INFO: renamed from: j */
    public final xw5 f3951j;

    /* JADX INFO: renamed from: k */
    public final ECPoint f3952k;

    /* JADX INFO: renamed from: l */
    public final e75 f3953l;

    /* JADX INFO: renamed from: m */
    public final e75 f3954m;

    /* JADX INFO: renamed from: n */
    public final Integer f3955n;

    public dx5(xw5 xw5Var, ECPoint eCPoint, e75 e75Var, e75 e75Var2, Integer num) {
        this.f3951j = xw5Var;
        this.f3952k = eCPoint;
        this.f3953l = e75Var;
        this.f3954m = e75Var2;
        this.f3955n = num;
    }

    /* JADX INFO: renamed from: E0 */
    public static e75 m3232E0(po5 po5Var, Integer num) {
        if (po5Var == po5.f13567B) {
            return c46.f2050a;
        }
        if (num == null) {
            C0522cg.m1953m("idRequirement must be non-null for EciesParameters.Variant: ".concat(String.valueOf(po5Var)));
            return null;
        }
        if (po5Var == po5.f13566A) {
            return c46.m1835a(num.intValue());
        }
        if (po5Var == po5.f13578z) {
            return c46.m1836b(num.intValue());
        }
        C0522cg.m1953m("Unknown EciesParameters.Variant: ".concat(String.valueOf(po5Var)));
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public static dx5 m3233F0(xw5 xw5Var, ECPoint eCPoint, Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        vw5 vw5Var = xw5Var.f19251a;
        po5 po5Var = xw5Var.f19254d;
        if (vw5Var.equals(vw5.f17927e)) {
            nl5.m7797e("createForNistCurve may only be called with parameters for NIST curve");
            return null;
        }
        m3235H0(po5Var, num);
        if (vw5Var == vw5.f17924b) {
            curve = s16.f15128a.getCurve();
        } else if (vw5Var == vw5.f17925c) {
            curve = s16.f15129b.getCurve();
        } else {
            if (vw5Var != vw5.f17926d) {
                C0522cg.m1952l("Unable to determine NIST curve type for ".concat(String.valueOf(vw5Var)));
                return null;
            }
            curve = s16.f15130c.getCurve();
        }
        s16.m9723g(eCPoint, curve);
        return new dx5(xw5Var, eCPoint, null, m3232E0(po5Var, num), num);
    }

    /* JADX INFO: renamed from: G0 */
    public static dx5 m3234G0(xw5 xw5Var, e75 e75Var, Integer num) throws GeneralSecurityException {
        vw5 vw5Var = xw5Var.f19251a;
        po5 po5Var = xw5Var.f19254d;
        if (!vw5Var.equals(vw5.f17927e)) {
            nl5.m7797e("createForCurveX25519 may only be called with parameters for curve X25519");
            return null;
        }
        m3235H0(po5Var, num);
        if (e75Var.f4142a.length == 32) {
            return new dx5(xw5Var, null, e75Var, m3232E0(po5Var, num), num);
        }
        nl5.m7797e("Encoded public point byte length for X25519 curve must be 32");
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public static void m3235H0(po5 po5Var, Integer num) throws GeneralSecurityException {
        po5 po5Var2 = po5.f13567B;
        if (!po5Var.equals(po5Var2) && num == null) {
            throw new GeneralSecurityException(n32.m7633i("'idRequirement' must be non-null for ", String.valueOf(po5Var), " variant."));
        }
        if (po5Var == po5Var2 && num != null) {
            nl5.m7797e("'idRequirement' must be null for NO_PREFIX variant.");
        }
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return this.f3955n;
    }

    @Override // p000.jy5
    /* JADX INFO: renamed from: D0 */
    public final e75 mo3236D0() {
        return this.f3954m;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f3951j;
    }
}
