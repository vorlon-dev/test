package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ai1 extends ji1 {
    public ai1() {
        super("ForeignContent", 23);
    }

    @Override // p000.ji1
    /* JADX INFO: renamed from: d */
    public final boolean mo383d(ag4 ag4Var, kh1 kh1Var) {
        C2998xf c2998xf;
        C2998xf c2998xf2;
        C2998xf c2998xf3;
        gq0 gq0VarM6799h;
        int iM1357C = ba0.m1357C(ag4Var.f299a);
        if (iM1357C == 0) {
            kh1Var.m6802k(this);
            return true;
        }
        if (iM1357C == 1) {
            xf4 xf4Var = (xf4) ag4Var;
            if (j74.m6344c(xf4Var.f19645e, u30.f16703N)) {
                return kh1Var.f9226l.mo383d(ag4Var, kh1Var);
            }
            if (xf4Var.f19645e.equals(ContentType.Font.TYPE) && (((c2998xf = xf4Var.f19647g) != null && c2998xf.m11284k(TtmlNode.ATTR_TTS_COLOR) != -1) || (((c2998xf2 = xf4Var.f19647g) != null && c2998xf2.m11284k("face") != -1) || ((c2998xf3 = xf4Var.f19647g) != null && c2998xf3.m11284k(ContentDisposition.Parameters.Size) != -1)))) {
                return kh1Var.f9226l.mo383d(ag4Var, kh1Var);
            }
            String str = kh1Var.m6799h().f6074d.f7129a;
            kh1Var.m6817z(xf4Var, str);
            yi4 yi4VarM4903g = kh1Var.f9223i.m7181d(xf4Var.f19644d.m1568x(), xf4Var.f19645e, str, kh1Var.f9222h.f17547a).m4903g();
            if (yi4VarM4903g != null) {
                boolean zEquals = xf4Var.f19645e.equals("script");
                gg4 gg4Var = kh1Var.f9217c;
                if (zEquals) {
                    gg4Var.m4173o(yi4.f19751f);
                    return true;
                }
                gg4Var.m4173o(yi4VarM4903g);
            }
        } else if (iM1357C == 2) {
            wf4 wf4Var = (wf4) ag4Var;
            if (wf4Var.f19645e.equals("br") || wf4Var.f19645e.equals(TtmlNode.TAG_P)) {
                return kh1Var.f9226l.mo383d(ag4Var, kh1Var);
            }
            if (wf4Var.f19645e.equals("script") && kh1Var.f9219e.size() != 0 && (gq0VarM6799h = kh1Var.m6799h()) != null) {
                ic4 ic4Var = gq0VarM6799h.f6074d;
                if (ic4Var.f7131c.equals("script") && ic4Var.f7129a.equals("http://www.w3.org/2000/svg")) {
                    kh1Var.m6779F();
                    return true;
                }
            }
            ArrayList arrayList = kh1Var.f9219e;
            if (arrayList.isEmpty()) {
                C0522cg.m1953m("Stack unexpectedly empty");
                return false;
            }
            int size = arrayList.size() - 1;
            gq0 gq0Var = (gq0) arrayList.get(size);
            if (!gq0Var.m11747o(wf4Var.f19645e)) {
                kh1Var.m6802k(this);
            }
            while (size != 0) {
                if (gq0Var.m11747o(wf4Var.f19645e)) {
                    String str2 = gq0Var.f6074d.f7131c;
                    for (int size2 = kh1Var.f9219e.size() - 1; size2 >= 0 && !kh1Var.m6779F().m11747o(str2); size2--) {
                    }
                    break;
                }
                size--;
                gq0Var = (gq0) arrayList.get(size);
                if (gq0Var.f6074d.f7129a.equals("http://www.w3.org/1999/xhtml")) {
                    return kh1Var.f9226l.mo383d(ag4Var, kh1Var);
                }
            }
        } else {
            if (iM1357C == 3) {
                kh1Var.m6814w((tf4) ag4Var);
                return true;
            }
            if (iM1357C == 4) {
                sf4 sf4Var = (sf4) ag4Var;
                if (ji1.m6516a(sf4Var)) {
                    kh1Var.m6812u(sf4Var, false);
                    return true;
                }
                kh1Var.m6812u(sf4Var, true);
                kh1Var.f9235u = false;
                return true;
            }
            if (iM1357C != 6) {
                C0522cg.m1953m("Unexpected state: ".concat(vc4.m10673z(ag4Var.f299a)));
                return false;
            }
        }
        return true;
    }
}
