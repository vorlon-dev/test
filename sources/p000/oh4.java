package p000;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum oh4 extends yi4 {
    public oh4() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        c2393jy.m6632g0();
        String strM6619U = c2393jy.m6619U(yi4.f19720H0);
        if (strM6619U.length() > 0) {
            gg4Var.f5886j.f19649i.m1555j(strM6619U);
        }
        int iM6632g0 = c2393jy.m6632g0();
        char cM6637p = c2393jy.m6637p();
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.f5886j.m11595g((char) 65533, iM6632g0, c2393jy.m6632g0());
            return;
        }
        if (cM6637p != ' ') {
            if (cM6637p != '\"' && cM6637p != '`') {
                rg4 rg4Var = yi4.f19741a;
                if (cM6637p == 65535) {
                    gg4Var.m4170l(this);
                    gg4Var.m4173o(rg4Var);
                    return;
                }
                if (cM6637p != '\t' && cM6637p != '\n' && cM6637p != '\f' && cM6637p != '\r') {
                    if (cM6637p == '&') {
                        int[] iArrM4161c = gg4Var.m4161c('>', true);
                        yf4 yf4Var = gg4Var.f5886j;
                        if (iArrM4161c != null) {
                            yf4Var.m11596h(iM6632g0, c2393jy.m6632g0(), iArrM4161c);
                            return;
                        } else {
                            yf4Var.m11595g('&', iM6632g0, c2393jy.m6632g0());
                            return;
                        }
                    }
                    if (cM6637p != '\'') {
                        switch (cM6637p) {
                            case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                            case '=':
                                break;
                            case '>':
                                gg4Var.m4169k();
                                gg4Var.m4173o(rg4Var);
                                break;
                            default:
                                gg4Var.f5886j.m11595g(cM6637p, iM6632g0, c2393jy.m6632g0());
                                break;
                        }
                        return;
                    }
                }
            }
            gg4Var.m4171m(this);
            gg4Var.f5886j.m11595g(cM6637p, iM6632g0, c2393jy.m6632g0());
            return;
        }
        gg4Var.m4173o(yi4.f19737W);
    }
}
