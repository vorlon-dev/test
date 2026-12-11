package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class au2 extends cu2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1099a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f1100b;

    public au2(String str) {
        StringBuilder sbM6343b = j74.m6343b();
        j74.m6342a(sbM6343b, str, false);
        this.f1100b = nz1.m7919y(j74.m6352k(sbM6343b));
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        switch (this.f1099a) {
            case 0:
                return 6;
            default:
                return 8;
        }
    }

    @Override // p000.cu2
    /* JADX INFO: renamed from: g */
    public final boolean mo1237g(yt2 yt2Var) {
        int i = this.f1099a;
        Object obj = this.f1100b;
        switch (i) {
            case 0:
                return nz1.m7919y(yt2Var.mo4261s()).contains((String) obj);
            default:
                return ((qm3) obj).mo9293b(yt2Var.mo4261s()).mo4282a();
        }
    }

    public final String toString() {
        int i = this.f1099a;
        Object obj = this.f1100b;
        switch (i) {
            case 0:
                return n32.m7633i(":contains(", (String) obj, ")");
            default:
                return String.format(":matches(%s)", (qm3) obj);
        }
    }

    public au2(qm3 qm3Var) {
        this.f1100b = qm3Var;
    }
}
