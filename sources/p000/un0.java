package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class un0 extends gq0 {

    /* JADX INFO: renamed from: A */
    public int f17086A;

    /* JADX INFO: renamed from: y */
    public tn0 f17087y;

    /* JADX INFO: renamed from: z */
    public y93 f17088z;

    public un0(String str, String str2, y93 y93Var) {
        super(new ic4("#root", nz1.m7920z("#root"), str), str2, null);
        this.f17087y = new tn0();
        this.f17086A = 1;
        this.f17088z = y93Var;
    }

    @Override // p000.gq0, p000.yt2
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final un0 mo4257i() {
        un0 un0Var = (un0) super.mo4257i();
        C2998xf c2998xf = this.f6076f;
        if (c2998xf != null) {
            un0Var.f6076f = c2998xf.clone();
        }
        un0Var.f17087y = this.f17087y.clone();
        return un0Var;
    }

    @Override // p000.gq0, p000.yt2
    /* JADX INFO: renamed from: r */
    public final String mo1588r() {
        return "#document";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [lx4] */
    /* JADX WARN: Type inference failed for: r4v2, types: [fu2] */
    /* JADX WARN: Type inference failed for: r4v3, types: [lx4, vf3] */
    @Override // p000.yt2
    /* JADX INFO: renamed from: u */
    public final String mo10402u() {
        ?? lx4Var;
        StringBuilder sbM6343b = j74.m6343b();
        yt2 yt2VarM11745l = m11745l();
        if (yt2VarM11745l != null) {
            i15 i15VarM4792x = i15.m4792x(sbM6343b);
            un0 un0VarM11750w = yt2VarM11745l.m11750w();
            if (un0VarM11750w == null) {
                un0VarM11750w = new un0();
            }
            tn0 tn0Var = un0VarM11750w.f17087y;
            tn0Var.getClass();
            int i = 23;
            if (tn0Var.f16294c) {
                lx4Var = new vf3(yt2VarM11745l, i15VarM4792x, tn0Var, i);
                lx4Var.f17651y = false;
                for (yt2 yt2Var = yt2VarM11745l; yt2Var != null; yt2Var = yt2Var.f20004a) {
                    if ((yt2Var instanceof gq0) && ((gq0) yt2Var).f6074d.m4899c(64)) {
                        lx4Var.f17651y = true;
                        break;
                    }
                }
            } else {
                lx4Var = new lx4(yt2VarM11745l, i15VarM4792x, tn0Var, i);
            }
            while (yt2VarM11745l != null) {
                lx4Var.m3899l(yt2VarM11745l);
                yt2VarM11745l = yt2VarM11745l.m11749q();
            }
        }
        String strM6352k = j74.m6352k(sbM6343b);
        un0 un0VarM11750w2 = m11750w();
        if (un0VarM11750w2 == null) {
            un0VarM11750w2 = new un0();
        }
        return un0VarM11750w2.f17087y.f16294c ? strM6352k.trim() : strM6352k;
    }

    public un0() {
        this("http://www.w3.org/1999/xhtml", "", new y93(new kh1()));
    }
}
