package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ex5 extends gy5 {

    /* JADX INFO: renamed from: j */
    public final nx5 f4655j;

    /* JADX INFO: renamed from: k */
    public final v45 f4656k;

    public ex5(nx5 nx5Var, v45 v45Var) {
        this.f4655j = nx5Var;
        this.f4656k = v45Var;
    }

    /* JADX INFO: renamed from: E0 */
    public static ex5 m3478E0(nx5 nx5Var, v45 v45Var) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        cx5 cx5Var = nx5Var.f11447j;
        e75 e75Var = (e75) v45Var.f17465b;
        bx5 bx5Var = cx5Var.f3310a;
        int length = e75Var.f4142a.length;
        String str = "Encoded private key byte length for " + String.valueOf(bx5Var) + " must be %d, not " + length;
        bx5 bx5Var2 = bx5.f1851h;
        bx5 bx5Var3 = bx5.f1850g;
        bx5 bx5Var4 = bx5.f1849f;
        bx5 bx5Var5 = bx5.f1848e;
        bx5 bx5Var6 = bx5.f1847d;
        if (bx5Var == bx5Var6) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else if (bx5Var == bx5Var5) {
            if (length != 48) {
                throw new GeneralSecurityException(String.format(str, 48));
            }
        } else if (bx5Var == bx5Var4) {
            if (length != 66) {
                throw new GeneralSecurityException(String.format(str, 66));
            }
        } else if (bx5Var == bx5Var3) {
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (bx5Var != bx5Var2) {
                throw new GeneralSecurityException("Unable to validate private key length for ".concat(String.valueOf(bx5Var)));
            }
            if (length != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        }
        byte[] bArrM3329b = nx5Var.f11448k.m3329b();
        byte[] bArrM3329b2 = e75Var.m3329b();
        if (bx5Var == bx5Var6 || bx5Var == bx5Var5 || bx5Var == bx5Var4) {
            if (bx5Var == bx5Var6) {
                eCParameterSpec = s16.f15128a;
            } else if (bx5Var == bx5Var5) {
                eCParameterSpec = s16.f15129b;
            } else {
                if (bx5Var != bx5Var4) {
                    C0522cg.m1952l("Unable to determine NIST curve params for ".concat(String.valueOf(bx5Var)));
                    return null;
                }
                eCParameterSpec = s16.f15130c;
            }
            BigInteger order = eCParameterSpec.getOrder();
            BigInteger bigIntegerM3005u0 = dc0.m3005u0(bArrM3329b2);
            if (bigIntegerM3005u0.signum() <= 0 || bigIntegerM3005u0.compareTo(order) >= 0) {
                nl5.m7797e("Invalid private key.");
                return null;
            }
            if (!s16.m9719c(bigIntegerM3005u0, eCParameterSpec).equals(pd6.m8852Y(eCParameterSpec.getCurve(), ug6.f17012a, bArrM3329b))) {
                nl5.m7797e("Invalid private key for public key.");
                return null;
            }
        } else if (bx5Var == bx5Var3) {
            if (!Arrays.equals(q65.m9069I(bArrM3329b2), bArrM3329b)) {
                nl5.m7797e("Invalid private key for public key.");
                return null;
            }
        } else if (bx5Var != bx5Var2) {
            C0522cg.m1952l("Unable to validate key pair for ".concat(String.valueOf(bx5Var)));
            return null;
        }
        return new ex5(nx5Var, v45Var);
    }

    @Override // p000.gy5
    /* JADX INFO: renamed from: D0 */
    public final /* synthetic */ dc0 mo3479D0() {
        return this.f4655j;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f4655j.f11447j;
    }
}
