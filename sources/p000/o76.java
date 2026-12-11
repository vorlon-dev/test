package p000;

import java.io.Serializable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o76 implements i76 {

    /* JADX INFO: renamed from: a */
    public final Serializable f11654a;

    /* JADX INFO: renamed from: b */
    public final Object f11655b;

    public o76(byte[] bArr, Provider provider) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
            throw null;
        }
        this.f11654a = new SecretKeySpec(bArr, "AES");
        this.f11655b = provider;
    }

    /* JADX INFO: renamed from: a */
    public void m8006a(lb4 lb4Var, jf4 jf4Var) {
        lx5 lx5Var = new lx5(jf4Var);
        TreeMap treeMap = (TreeMap) this.f11654a;
        for (Integer num : treeMap.keySet()) {
            i65 i65VarClone = ((i65) jf4Var.f8404c).clone();
            mi5 mi5VarMo386g = ((ai5) treeMap.get(num)).mo386g(lb4Var, Collections.singletonList(lx5Var));
            int iM11635A = mi5VarMo386g instanceof jd5 ? yk3.m11635A(((jd5) mi5VarMo386g).f8364a.doubleValue()) : -1;
            if (iM11635A == 2 || iM11635A == -1) {
                jf4Var.f8404c = i65VarClone;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.f11655b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            mi5 mi5VarMo386g2 = ((ai5) treeMap2.get((Integer) it.next())).mo386g(lb4Var, Collections.singletonList(lx5Var));
            if (mi5VarMo386g2 instanceof jd5) {
                yk3.m11635A(((jd5) mi5VarMo386g2).f8364a.doubleValue());
            }
        }
    }

    @Override // p000.i76
    /* JADX INFO: renamed from: b */
    public byte[] mo4837b(int i, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Mac mac = Mac.getInstance("AESCMAC", (Provider) this.f11655b);
        mac.init((SecretKeySpec) this.f11654a);
        byte[] bArrDoFinal = mac.doFinal(bArr);
        return i == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i);
    }

    public o76() {
        this.f11654a = new TreeMap();
        this.f11655b = new TreeMap();
    }
}
