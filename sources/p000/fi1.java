package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum fi1 extends ji1 {
    public fi1() {
        super("AfterHead", 5);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ji1.m6516a(ag4Var)) {
            kh1Var.m6812u((sf4) ag4Var, false);
        } else if (ag4Var.m362a()) {
            kh1Var.m6814w((tf4) ag4Var);
        } else if (ag4Var.m363b()) {
            kh1Var.m6802k(this);
        } else {
            boolean zM366e = ag4Var.m366e();
            di1 di1Var = ji1.f8481d;
            if (zM366e) {
                xf4 xf4Var = (xf4) ag4Var;
                String strM11600l = xf4Var.m11600l();
                boolean zEquals = strM11600l.equals("html");
                gi1 gi1Var = ji1.f8484v;
                if (zEquals) {
                    return gi1Var.mo383d(ag4Var, kh1Var);
                }
                if (strM11600l.equals(TtmlNode.TAG_BODY)) {
                    kh1Var.m6815x(xf4Var);
                    kh1Var.f9235u = false;
                    kh1Var.f9226l = gi1Var;
                } else if (strM11600l.equals("frameset")) {
                    kh1Var.m6815x(xf4Var);
                    kh1Var.f9226l = ji1.f8472I;
                } else if (j74.m6345d(strM11600l, u30.f16720i)) {
                    kh1Var.m6802k(this);
                    gq0 gq0Var = kh1Var.f9229o;
                    kh1Var.f9219e.add(gq0Var);
                    di1Var.mo383d(ag4Var, kh1Var);
                    kh1Var.m6788O(gq0Var);
                } else {
                    if (strM11600l.equals(TtmlNode.TAG_HEAD)) {
                        kh1Var.m6802k(this);
                        return false;
                    }
                    kh1Var.m6784K(TtmlNode.TAG_BODY);
                    kh1Var.f9235u = true;
                    kh1Var.m6782I(ag4Var);
                }
            } else if (ag4Var.m365d()) {
                String strM11600l2 = ((wf4) ag4Var).m11600l();
                if (j74.m6345d(strM11600l2, u30.f16717f)) {
                    kh1Var.m6784K(TtmlNode.TAG_BODY);
                    kh1Var.f9235u = true;
                    kh1Var.m6782I(ag4Var);
                } else {
                    if (!strM11600l2.equals("template")) {
                        kh1Var.m6802k(this);
                        return false;
                    }
                    di1Var.mo383d(ag4Var, kh1Var);
                }
            } else {
                kh1Var.m6784K(TtmlNode.TAG_BODY);
                kh1Var.f9235u = true;
                kh1Var.m6782I(ag4Var);
            }
        }
        return true;
    }
}
