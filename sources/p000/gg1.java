package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gg1 implements n92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5856a;

    /* JADX INFO: renamed from: b */
    public final Object f5857b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5858c;

    public /* synthetic */ gg1(int i, Object obj, Object obj2) {
        this.f5856a = i;
        this.f5858c = obj;
        this.f5857b = obj2;
    }

    @Override // p000.n92
    /* JADX INFO: renamed from: a */
    public final void mo1907a(y60 y60Var) {
        m92 jb3Var;
        int i = this.f5856a;
        Object obj = this.f5857b;
        Object obj2 = this.f5858c;
        switch (i) {
            case 0:
                ((n92) obj).mo1907a(y60Var);
                ((hg1) obj2).f6599f.mo1907a(y60Var);
                break;
            case 1:
                p83 p83Var = (p83) obj2;
                p83Var.f13252w = y60Var;
                if (!p83Var.f13251v) {
                    ((n92) obj).mo1907a(y60Var);
                }
                break;
            default:
                kb3 kb3Var = (kb3) obj2;
                gk5 gk5Var = kb3Var.f9080f;
                rl5 rl5Var = (rl5) obj;
                x60 x60Var = y60Var.f19441a;
                if (x60Var != x60.f18737e) {
                    x60 x60Var2 = x60.f18736d;
                    x60 x60Var3 = x60.f18735c;
                    if (x60Var == x60Var3 || x60Var == x60Var2) {
                        gk5Var.mo1850w();
                    }
                    if (kb3Var.f9082h == x60Var3) {
                        if (x60Var != x60.f18733a) {
                            if (x60Var == x60Var2) {
                                kb3Var.mo4463e();
                            }
                            break;
                        }
                    }
                    int iOrdinal = x60Var.ordinal();
                    if (iOrdinal == 0) {
                        jb3Var = new jb3(k92.f9029e);
                    } else if (iOrdinal == 1) {
                        jb3Var = new jb3(k92.m6703b(rl5Var, null));
                    } else if (iOrdinal == 2) {
                        jb3Var = new jb3(k92.m6702a(y60Var.f19442b));
                    } else if (iOrdinal != 3) {
                        a73.m208s(x60Var, "Unsupported state:");
                    } else {
                        jb3Var = new fb3(kb3Var, rl5Var);
                    }
                    kb3Var.f9082h = x60Var;
                    gk5Var.mo1844I(x60Var, jb3Var);
                    break;
                }
                break;
        }
    }
}
