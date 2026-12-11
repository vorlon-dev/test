package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kb6 implements InterfaceC1426f5 {

    /* JADX INFO: renamed from: a */
    public final int f9085a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1344e5 f9086b;

    public kb6(ff5 ff5Var) {
        ff5Var.getClass();
        String str = ff5Var.f4984c;
        AbstractC1344e5 m76Var = null;
        if (str == null) {
            this.f9085a = 3;
            this.f9086b = null;
            return;
        }
        int i = 5;
        switch (str) {
            case "REVERT_SECOND_FACTOR_ADDITION":
                i = 6;
                break;
            case "PASSWORD_RESET":
                i = 0;
                break;
            case "VERIFY_EMAIL":
                i = 1;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                break;
            case "EMAIL_SIGNIN":
                i = 4;
                break;
            case "RECOVER_EMAIL":
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        this.f9085a = i;
        if (i == 4 || i == 3) {
            this.f9086b = null;
            return;
        }
        cf5 cf5Var = ff5Var.f4985d;
        if (cf5Var != null) {
            String str2 = ff5Var.f4982a;
            an2 an2VarM8085g0 = AbstractC2606oe.m8085g0(cf5Var);
            m76Var = new m76();
            lh0.m7225h(str2);
            m76Var.f4074a = str2;
            lh0.m7228k(an2VarM8085g0);
        } else {
            String str3 = ff5Var.f4983b;
            String str4 = ff5Var.f4982a;
            if (str3 != null) {
                m76Var = new u56(str3, str4);
            } else if (str4 != null) {
                m76Var = new m76();
                lh0.m7225h(str4);
                m76Var.f4074a = str4;
            }
        }
        this.f9086b = m76Var;
    }
}
