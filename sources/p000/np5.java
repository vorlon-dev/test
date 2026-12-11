package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class np5 extends co5 {

    /* JADX INFO: renamed from: j */
    public final pp5 f11298j;

    /* JADX INFO: renamed from: k */
    public final v45 f11299k;

    /* JADX INFO: renamed from: l */
    public final e75 f11300l;

    /* JADX INFO: renamed from: m */
    public final Integer f11301m;

    public np5(pp5 pp5Var, v45 v45Var, e75 e75Var, Integer num) {
        this.f11298j = pp5Var;
        this.f11299k = v45Var;
        this.f11300l = e75Var;
        this.f11301m = num;
    }

    /* JADX INFO: renamed from: E0 */
    public static np5 m7808E0(qo5 qo5Var, v45 v45Var, Integer num) throws GeneralSecurityException {
        e75 e75VarM1836b;
        e75 e75Var = (e75) v45Var.f17465b;
        qo5 qo5Var2 = qo5.f14297y;
        if (qo5Var != qo5Var2 && num == null) {
            throw new GeneralSecurityException(n32.m7633i("For given Variant ", String.valueOf(qo5Var), " the value of idRequirement must be non-null"));
        }
        if (qo5Var == qo5Var2 && num != null) {
            nl5.m7797e("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (e75Var.f4142a.length != 32) {
            throw new GeneralSecurityException(n32.m7629e(e75Var.f4142a.length, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        pp5 pp5Var = new pp5(qo5Var);
        if (qo5Var == qo5Var2) {
            e75VarM1836b = c46.f2050a;
        } else if (qo5Var == qo5.f14296x) {
            e75VarM1836b = c46.m1835a(num.intValue());
        } else {
            if (qo5Var != qo5.f14295w) {
                C0522cg.m1953m("Unknown Variant: ".concat(String.valueOf(qo5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(num.intValue());
        }
        return new np5(pp5Var, v45Var, e75VarM1836b, num);
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return this.f11301m;
    }

    @Override // p000.co5
    /* JADX INFO: renamed from: D0 */
    public final e75 mo2022D0() {
        return this.f11300l;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ um5 mo150w0() {
        return this.f11298j;
    }
}
