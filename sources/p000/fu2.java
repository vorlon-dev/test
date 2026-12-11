package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface fu2 {
    /* JADX INFO: renamed from: i */
    void mo3897i(yt2 yt2Var, int i);

    /* JADX INFO: renamed from: l */
    default void m3899l(yt2 yt2Var) {
        oq4.m8563C(yt2Var);
        yt2 yt2VarM11749q = yt2Var.m11749q();
        char c = 0;
        int i = 0;
        while (true) {
            if (c == 0) {
                gq0 gq0Var = yt2Var.f20004a;
                yt2 yt2VarM11749q2 = yt2Var.m11749q();
                int iM11743C = gq0Var != null ? yt2Var.m11743C() : 0;
                mo3897i(yt2Var, i);
                if (gq0Var != null && yt2Var.f20004a != gq0Var) {
                    yt2Var = iM11743C < gq0Var.f6075e.size() ? gq0Var.m11744g(iM11743C) : null;
                    yt2 yt2Var2 = i == 0 ? yt2VarM11749q : yt2VarM11749q2;
                    if (yt2Var == null || yt2Var == yt2Var2) {
                        if (i == 0) {
                            return;
                        }
                        if (yt2VarM11749q2 == null || yt2VarM11749q2.f20004a != gq0Var) {
                            i--;
                            c = 2;
                            yt2Var = gq0Var;
                        } else {
                            yt2Var = yt2VarM11749q2;
                        }
                    }
                }
                c = 1;
            } else {
                if (c != 1 || yt2Var.mo4256h() <= 0) {
                    mo3898j(yt2Var, i);
                    yt2 yt2VarM11749q3 = yt2Var.m11749q();
                    if (i == 0) {
                        if (yt2VarM11749q3 == null || yt2VarM11749q3 == yt2VarM11749q) {
                            return;
                        }
                    } else if (yt2VarM11749q3 == null) {
                        yt2Var = yt2Var.f20004a;
                        i--;
                        c = 2;
                    }
                    yt2Var = yt2VarM11749q3;
                } else {
                    yt2Var = yt2Var.m11744g(0);
                    i++;
                }
                c = 0;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    default void mo3898j(yt2 yt2Var, int i) {
    }
}
