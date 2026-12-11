package p000;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yw5 extends gy5 {

    /* JADX INFO: renamed from: j */
    public final dx5 f20100j;

    /* JADX INFO: renamed from: k */
    public final kd1 f20101k;

    /* JADX INFO: renamed from: l */
    public final v45 f20102l;

    public yw5(dx5 dx5Var, kd1 kd1Var, v45 v45Var) {
        this.f20100j = dx5Var;
        this.f20101k = kd1Var;
        this.f20102l = v45Var;
    }

    /* JADX INFO: renamed from: E0 */
    public static ECParameterSpec m11802E0(vw5 vw5Var) {
        if (vw5Var == vw5.f17924b) {
            return s16.f15128a;
        }
        if (vw5Var == vw5.f17925c) {
            return s16.f15129b;
        }
        if (vw5Var == vw5.f17926d) {
            return s16.f15130c;
        }
        C0522cg.m1952l("Unable to determine NIST curve type for ".concat(String.valueOf(vw5Var)));
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public static yw5 m11803F0(dx5 dx5Var, kd1 kd1Var) throws GeneralSecurityException {
        ECPoint eCPoint = dx5Var.f3952k;
        if (eCPoint == null) {
            nl5.m7797e("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
            return null;
        }
        BigInteger bigInteger = (BigInteger) kd1Var.f9110b;
        vw5 vw5Var = dx5Var.f3951j.f19251a;
        BigInteger order = m11802E0(vw5Var).getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            nl5.m7797e("Invalid private value");
            return null;
        }
        if (s16.m9719c(bigInteger, m11802E0(vw5Var)).equals(eCPoint)) {
            return new yw5(dx5Var, kd1Var, null);
        }
        nl5.m7797e("Invalid private value");
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public static yw5 m11804G0(dx5 dx5Var, v45 v45Var) throws GeneralSecurityException {
        e75 e75Var = dx5Var.f3953l;
        if (e75Var == null) {
            nl5.m7797e("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
            return null;
        }
        byte[] bArrM3329b = ((e75) v45Var.f17465b).m3329b();
        byte[] bArrM3329b2 = e75Var.m3329b();
        if (bArrM3329b.length != 32) {
            nl5.m7797e("Private key bytes length for X25519 curve must be 32");
            return null;
        }
        if (Arrays.equals(q65.m9069I(bArrM3329b), bArrM3329b2)) {
            return new yw5(dx5Var, null, v45Var);
        }
        nl5.m7797e("Invalid private key for public key.");
        return null;
    }

    @Override // p000.gy5
    /* JADX INFO: renamed from: D0 */
    public final /* synthetic */ dc0 mo3479D0() {
        return this.f20100j;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f20100j.f3951j;
    }
}
