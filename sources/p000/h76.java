package p000;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h76 extends dc0 {

    /* JADX INFO: renamed from: j */
    public final f76 f6412j;

    /* JADX INFO: renamed from: k */
    public final v45 f6413k;

    public h76(f76 f76Var, v45 v45Var) {
        this.f6412j = f76Var;
        this.f6413k = v45Var;
    }

    /* JADX INFO: renamed from: D0 */
    public static h76 m4442D0(f76 f76Var, v45 v45Var) throws GeneralSecurityException {
        if (f76Var.f4874a == ((e75) v45Var.f17465b).f4142a.length) {
            return new h76(f76Var, v45Var);
        }
        nl5.m7797e("Key size mismatch");
        return null;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: B0 */
    public final Integer mo148B0() {
        return null;
    }

    @Override // p000.dc0
    /* JADX INFO: renamed from: w0 */
    public final um5 mo150w0() {
        return this.f6412j;
    }
}
