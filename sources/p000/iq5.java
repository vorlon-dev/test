package p000;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iq5 extends co5 {

    /* JADX INFO: renamed from: j */
    public final gq5 f7477j;

    /* JADX INFO: renamed from: k */
    public final e75 f7478k;

    /* JADX INFO: renamed from: l */
    public final Integer f7479l;

    public iq5(gq5 gq5Var, e75 e75Var, Integer num) {
        this.f7477j = gq5Var;
        this.f7478k = e75Var;
        this.f7479l = num;
    }

    /* JADX INFO: renamed from: E0 */
    public static iq5 m5730E0(gq5 gq5Var, Integer num) throws GeneralSecurityException {
        e75 e75VarM3328a;
        ll5 ll5Var = gq5Var.f6089b;
        if (ll5Var == ll5.f10061x) {
            if (num == null) {
                nl5.m7797e("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            e75VarM3328a = e75.m3328a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (ll5Var != ll5.f10062y) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(ll5Var)));
            }
            if (num != null) {
                nl5.m7797e("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            e75VarM3328a = e75.m3328a(new byte[0]);
        }
        return new iq5(gq5Var, e75VarM3328a, num);
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return this.f7479l;
    }

    @Override // p000.co5
    /* JADX INFO: renamed from: D0 */
    public final e75 mo2022D0() {
        return this.f7478k;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f7477j;
    }
}
