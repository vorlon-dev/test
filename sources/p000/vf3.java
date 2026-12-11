package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class vf3 extends lx4 {

    /* JADX INFO: renamed from: y */
    public boolean f17651y;

    /* JADX INFO: renamed from: P */
    public static boolean m10678P(yt2 yt2Var) {
        return (yt2Var instanceof wc4) && j74.m6347f(((wc4) yt2Var).m6322D());
    }

    /* JADX INFO: renamed from: Q */
    public boolean m10679Q(yt2 yt2Var) {
        if (yt2Var != null && (yt2Var instanceof gq0)) {
            gq0 gq0Var = (gq0) yt2Var;
            if (!gq0Var.m11747o("br") && !gq0Var.m4251N()) {
                if ((gq0Var.f6074d.f7132d & 1) == 0) {
                    if (!(gq0Var.f20004a instanceof un0)) {
                        gq0 gq0VarM4250M = gq0Var.m4250M();
                        for (int i = 0; i < 5 && gq0VarM4250M != null; i++) {
                            if (!gq0VarM4250M.m4251N() && (gq0VarM4250M.f6074d.f7132d & 1) != 0) {
                                gq0VarM4250M = gq0VarM4250M.m11748p();
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public boolean m10680R(yt2 yt2Var) {
        if (yt2Var != null && yt2Var != ((yt2) this.f10255b) && !this.f17651y && !m10678P(yt2Var)) {
            if (m10679Q(yt2Var)) {
                return true;
            }
            yt2 yt2VarM11751y = yt2Var.m11751y();
            while (m10678P(yt2VarM11751y)) {
                yt2VarM11751y = yt2VarM11751y.m11751y();
            }
            if (m10679Q(yt2VarM11751y)) {
                return true;
            }
            gq0 gq0Var = yt2Var.f20004a;
            if (m10679Q(gq0Var) && !gq0Var.f6074d.m4899c(8)) {
                yt2 yt2VarM11745l = gq0Var.m11745l();
                for (int i = 0; i < 5 && yt2VarM11745l != null; i++) {
                    if (!(yt2VarM11745l instanceof wc4)) {
                        if (yt2VarM11751y == null) {
                            return true;
                        }
                        if ((yt2VarM11751y instanceof wc4) || (!m10679Q(yt2VarM11751y) && (yt2VarM11751y instanceof gq0))) {
                            break;
                        }
                        return true;
                    }
                    yt2VarM11745l = yt2VarM11745l.m11749q();
                }
            }
        }
        return false;
    }

    @Override // p000.lx4
    /* JADX INFO: renamed from: k */
    public final void mo7337k(gq0 gq0Var, int i) {
        if (m10680R(gq0Var)) {
            m7328F(i);
        }
        gq0Var.mo1589v((i15) this.f10256c, (tn0) this.f10257d);
        if (gq0Var.f6074d.m4899c(64)) {
            this.f17651y = true;
        }
    }

    @Override // p000.lx4
    /* JADX INFO: renamed from: n */
    public final void mo7338n(j62 j62Var, int i) {
        if (m10680R(j62Var)) {
            m7328F(i);
        }
        j62Var.mo1589v((i15) this.f10256c, (tn0) this.f10257d);
    }

    @Override // p000.lx4
    /* JADX INFO: renamed from: o */
    public final void mo7339o(gq0 gq0Var, int i) {
        yt2 yt2VarM11745l = gq0Var.m11745l();
        while (m10678P(yt2VarM11745l)) {
            yt2VarM11745l = yt2VarM11745l.m11749q();
        }
        if (m10680R(yt2VarM11745l)) {
            m7328F(i);
        }
        gq0Var.mo4252O((i15) this.f10256c, (tn0) this.f10257d);
        if (this.f17651y && gq0Var.f6074d.m4899c(64)) {
            do {
                gq0Var = gq0Var.f20004a;
                if (gq0Var == null) {
                    this.f17651y = false;
                    return;
                }
            } while ((gq0Var.f6074d.f7132d & 64) == 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e A[PHI: r1
  0x000e: PHI (r1v3 int) = (r1v0 int), (r1v2 int), (r1v2 int) binds: [B:5:0x000c, B:27:0x004a, B:29:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.lx4
    /* JADX INFO: renamed from: p */
    public final void mo7340p(wc4 wc4Var, int i, int i2) {
        int i3 = 0;
        if (!this.f17651y) {
            int i4 = 4;
            if (m10679Q(wc4Var.f20004a)) {
                yt2 yt2VarM11751y = wc4Var.m11751y();
                yt2 yt2VarM11749q = wc4Var.m11749q();
                if ((!(yt2VarM11751y instanceof gq0) || m10679Q(yt2VarM11751y)) && (yt2VarM11751y == null || (!(yt2VarM11751y instanceof wc4) && m10680R(yt2VarM11751y)))) {
                    i4 = 12;
                }
                if (yt2VarM11749q != null && ((yt2VarM11749q instanceof wc4) || !m10680R(yt2VarM11749q))) {
                    while (m10678P(yt2VarM11749q)) {
                        yt2VarM11749q = yt2VarM11749q.m11749q();
                    }
                    if (!(yt2VarM11749q instanceof wc4) || !j74.m6350i(((j62) yt2VarM11749q).m6322D().codePointAt(0))) {
                        i3 = i4;
                    }
                }
                i3 = i4 | 16;
            } else {
                i3 = i4;
            }
            if (!j74.m6347f(wc4Var.m6322D()) && m10679Q(wc4Var.f20004a) && m10680R(wc4Var)) {
                m7328F(i2);
            }
        }
        super.mo7340p(wc4Var, i3, i2);
    }
}
