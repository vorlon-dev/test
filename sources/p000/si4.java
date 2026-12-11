package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum si4 extends yi4 {
    public si4() {
        super("DoctypeInternalSubset", 67);
    }

    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        char c;
        bm0 bm0Var = gg4Var.f5888l.f16993h;
        while (true) {
            char c2 = 0;
            while (true) {
                char cM6637p = c2393jy.m6637p();
                if (cM6637p == 0) {
                    gg4Var.m4171m(this);
                    bm0Var.m1554i((char) 65533);
                } else if (cM6637p == '\"') {
                    bm0Var.m1554i(cM6637p);
                    c = 2;
                    if (c2 == 0) {
                        c2 = c;
                    } else if (c2 == 2) {
                        break;
                    }
                } else if (cM6637p == '\'') {
                    bm0Var.m1554i(cM6637p);
                    c = 1;
                    if (c2 == 0) {
                        c2 = c;
                    } else if (c2 == 1) {
                        break;
                    }
                } else if (cM6637p == '-') {
                    bm0Var.m1554i(cM6637p);
                    if (c2 == 3 && c2393jy.m6624Z("->")) {
                        bm0Var.m1555j("->");
                        break;
                    }
                } else if (cM6637p == '<') {
                    bm0Var.m1554i(cM6637p);
                    if (c2 == 0) {
                        if (c2393jy.m6624Z("!--")) {
                            bm0Var.m1555j("!--");
                            c2 = 3;
                        } else if (c2393jy.m6624Z("?")) {
                            bm0Var.m1554i('?');
                            c2 = 4;
                        }
                    }
                } else if (cM6637p == '?') {
                    bm0Var.m1554i(cM6637p);
                    if (c2 == 4 && c2393jy.m6627b0('>')) {
                        c2393jy.m6626b();
                        bm0Var.m1554i('>');
                        break;
                    }
                } else {
                    rg4 rg4Var = yi4.f19741a;
                    if (cM6637p != ']') {
                        if (cM6637p == 65535) {
                            gg4Var.m4170l(this);
                            gg4Var.m4168j();
                            gg4Var.m4173o(rg4Var);
                            return;
                        }
                        bm0Var.m1554i(cM6637p);
                    } else if (c2 == 0) {
                        c2393jy.m6634i();
                        int i = c2393jy.f8788d;
                        int i2 = c2393jy.f8789e;
                        char[] cArr = c2393jy.f8787c;
                        int i3 = i;
                        while (i3 < i2 && j74.m6350i(cArr[i3])) {
                            i3++;
                        }
                        c2393jy.f8788d = i3;
                        String strM6614o = i3 > i ? C2393jy.m6614o(c2393jy.f8787c, c2393jy.f8785a, i, i3 - i) : "";
                        if (c2393jy.m6627b0('>')) {
                            c2393jy.m6626b();
                            gg4Var.m4168j();
                            gg4Var.m4173o(rg4Var);
                            return;
                        }
                        bm0Var.m1554i(cM6637p);
                        bm0Var.m1555j(strM6614o);
                    } else {
                        bm0Var.m1554i(cM6637p);
                    }
                }
            }
        }
    }
}
