package p000;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum kh4 extends yi4 {
    public kh4() {
        super("BeforeAttributeValue", 36);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6637p = c2393jy.m6637p();
        oh4 oh4Var = yi4.f19746c0;
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.f5886j.m11595g((char) 65533, c2393jy.m6632g0() - 1, c2393jy.m6632g0());
            gg4Var.m4173o(oh4Var);
            return;
        }
        if (cM6637p != ' ') {
            if (cM6637p == '\"') {
                gg4Var.m4173o(yi4.f19742a0);
                return;
            }
            if (cM6637p != '`') {
                rg4 rg4Var = yi4.f19741a;
                if (cM6637p == 65535) {
                    gg4Var.m4170l(this);
                    gg4Var.m4169k();
                    gg4Var.m4173o(rg4Var);
                    return;
                }
                if (cM6637p == '\t' || cM6637p == '\n' || cM6637p == '\f' || cM6637p == '\r') {
                    return;
                }
                if (cM6637p == '&') {
                    c2393jy.m6636j0();
                    gg4Var.m4173o(oh4Var);
                    return;
                }
                if (cM6637p == '\'') {
                    gg4Var.m4173o(yi4.f19744b0);
                    return;
                }
                switch (cM6637p) {
                    case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                    case '=':
                        break;
                    case '>':
                        gg4Var.m4171m(this);
                        gg4Var.m4169k();
                        gg4Var.m4173o(rg4Var);
                        break;
                    default:
                        c2393jy.m6636j0();
                        gg4Var.m4173o(oh4Var);
                        break;
                }
                return;
            }
            gg4Var.m4171m(this);
            gg4Var.f5886j.m11595g(cM6637p, c2393jy.m6632g0() - 1, c2393jy.m6632g0());
            gg4Var.m4173o(oh4Var);
        }
    }
}
