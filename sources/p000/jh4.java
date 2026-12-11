package p000;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum jh4 extends yi4 {
    public jh4() {
        super("AfterAttributeName", 35);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char cM6637p = c2393jy.m6637p();
        ih4 ih4Var = yi4.f19738X;
        if (cM6637p == 0) {
            gg4Var.m4171m(this);
            gg4Var.f5886j.f19648h.m1554i((char) 65533);
            gg4Var.m4173o(ih4Var);
            return;
        }
        if (cM6637p != ' ') {
            if (cM6637p != '\"' && cM6637p != '\'') {
                if (cM6637p == '/') {
                    gg4Var.m4173o(yi4.f19750e0);
                    return;
                }
                rg4 rg4Var = yi4.f19741a;
                if (cM6637p == 65535) {
                    gg4Var.m4170l(this);
                    gg4Var.m4173o(rg4Var);
                    return;
                }
                if (cM6637p == '\t' || cM6637p == '\n' || cM6637p == '\f' || cM6637p == '\r') {
                    return;
                }
                switch (cM6637p) {
                    case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                        break;
                    case '=':
                        gg4Var.m4173o(yi4.f19740Z);
                        break;
                    case '>':
                        gg4Var.m4169k();
                        gg4Var.m4173o(rg4Var);
                        break;
                    default:
                        gg4Var.f5886j.m11599k();
                        c2393jy.m6636j0();
                        gg4Var.m4173o(ih4Var);
                        break;
                }
                return;
            }
            gg4Var.m4171m(this);
            gg4Var.f5886j.m11599k();
            gg4Var.f5886j.f19648h.m1554i(cM6637p);
            gg4Var.m4173o(ih4Var);
        }
    }
}
