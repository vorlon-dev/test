package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sf0 extends j62 {
    @Override // p000.yt2
    /* JADX INFO: renamed from: clone */
    public final Object mo4257i() {
        return (sf0) super.mo4257i();
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: i */
    public final yt2 mo4257i() {
        return (sf0) super.mo4257i();
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: r */
    public final String mo1588r() {
        return "#data";
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: v */
    public final void mo1589v(i15 i15Var, tn0 tn0Var) {
        String strM6322D = m6322D();
        if (tn0Var.f16297f != 2 || strM6322D.contains("<![CDATA[")) {
            i15Var.mo4796b(strM6322D);
            return;
        }
        gq0 gq0Var = this.f20004a;
        if (gq0Var != null && gq0Var.f6074d.f7131c.equals("script")) {
            i15Var.mo4796b("//<![CDATA[\n").mo4796b(strM6322D).mo4796b("\n//]]>");
            return;
        }
        gq0 gq0Var2 = this.f20004a;
        if (gq0Var2 == null || !gq0Var2.f6074d.f7131c.equals("style")) {
            i15Var.mo4796b("<![CDATA[").mo4796b(strM6322D).mo4796b("]]>");
        } else {
            i15Var.mo4796b("/*<![CDATA[*/\n").mo4796b(strM6322D).mo4796b("\n/*]]>*/");
        }
    }
}
