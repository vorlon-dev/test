package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum di1 extends ji1 {
    public di1() {
        super("InHead", 3);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        if (ji1.m6516a(ag4Var)) {
            kh1Var.m6812u((sf4) ag4Var, false);
            return true;
        }
        int iM1357C = ba0.m1357C(ag4Var.f299a);
        if (iM1357C == 0) {
            kh1Var.m6802k(this);
            return false;
        }
        if (iM1357C != 1) {
            if (iM1357C != 2) {
                if (iM1357C != 3) {
                    kh1Var.m6783J(TtmlNode.TAG_HEAD);
                    return kh1Var.m6782I(ag4Var);
                }
                kh1Var.m6814w((tf4) ag4Var);
                return true;
            }
            String strM11600l = ((wf4) ag4Var).m11600l();
            if (strM11600l.equals(TtmlNode.TAG_HEAD)) {
                kh1Var.m6779F();
                kh1Var.f9226l = ji1.f8483f;
                return true;
            }
            if (j74.m6345d(strM11600l, u30.f16716e)) {
                kh1Var.m6783J(TtmlNode.TAG_HEAD);
                return kh1Var.m6782I(ag4Var);
            }
            if (!strM11600l.equals("template")) {
                kh1Var.m6802k(this);
                return false;
            }
            if (!kh1Var.m6777C(strM11600l)) {
                kh1Var.m6802k(this);
                return true;
            }
            kh1Var.m6805n(true);
            if (!kh1Var.m6800i(strM11600l)) {
                kh1Var.m6802k(this);
            }
            kh1Var.m6780G(strM11600l);
            kh1Var.m6794c();
            kh1Var.m6781H();
            kh1Var.m6790Q();
            return true;
        }
        xf4 xf4Var = (xf4) ag4Var;
        String strM11600l2 = xf4Var.m11600l();
        if (strM11600l2.equals("html")) {
            return ji1.f8484v.mo383d(ag4Var, kh1Var);
        }
        if (j74.m6345d(strM11600l2, u30.f16714c)) {
            gq0 gq0VarM6816y = kh1Var.m6816y(xf4Var);
            if (strM11600l2.equals(TtmlNode.RUBY_BASE) && gq0VarM6816y.m11746m("href") && !kh1Var.f9228n) {
                String strMo6324a = gq0VarM6816y.mo6324a("href");
                if (strMo6324a.length() != 0) {
                    kh1Var.f9220f = strMo6324a;
                    kh1Var.f9228n = true;
                    un0 un0Var = kh1Var.f9218d;
                    un0Var.getClass();
                    un0Var.m4247J(strMo6324a);
                }
            }
            return true;
        }
        if (strM11600l2.equals("meta")) {
            kh1Var.m6816y(xf4Var);
            return true;
        }
        if (strM11600l2.equals(LinkHeader.Parameters.Title)) {
            ji1.m6517b(xf4Var, kh1Var, kh1Var.m6791R(xf4Var).m4903g());
            return true;
        }
        if (j74.m6345d(strM11600l2, u30.f16715d)) {
            ji1.m6517b(xf4Var, kh1Var, kh1Var.m6791R(xf4Var).m4903g());
            return true;
        }
        if (strM11600l2.equals("noscript")) {
            kh1Var.m6815x(xf4Var);
            kh1Var.f9226l = ji1.f8482e;
            return true;
        }
        if (strM11600l2.equals("script")) {
            kh1Var.f9217c.m4173o(yi4.f19751f);
            kh1Var.f9227m = kh1Var.f9226l;
            kh1Var.f9226l = ji1.f8485w;
            kh1Var.m6815x(xf4Var);
            return true;
        }
        if (strM11600l2.equals(TtmlNode.TAG_HEAD)) {
            kh1Var.m6802k(this);
            return false;
        }
        if (!strM11600l2.equals("template")) {
            kh1Var.m6783J(TtmlNode.TAG_HEAD);
            return kh1Var.m6782I(ag4Var);
        }
        kh1Var.m6815x(xf4Var);
        kh1Var.f9231q.add(null);
        kh1Var.f9235u = false;
        th1 th1Var = ji1.f8470G;
        kh1Var.f9226l = th1Var;
        kh1Var.m6785L(th1Var);
        return true;
    }
}
