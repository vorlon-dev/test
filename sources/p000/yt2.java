package p000;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yt2 implements Cloneable {

    /* JADX INFO: renamed from: c */
    public static final List f20003c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: a */
    public gq0 f20004a;

    /* JADX INFO: renamed from: b */
    public int f20005b;

    /* JADX INFO: renamed from: A */
    public void mo10581A(yt2 yt2Var) {
        oq4.m8615y(yt2Var.f20004a == this);
        gq0 gq0Var = (gq0) this;
        if (gq0Var.f6075e.f5322a) {
            ((ArrayList) mo4259k()).remove(yt2Var.f20005b);
        } else {
            ((ArrayList) mo4259k()).remove(yt2Var);
        }
        gq0Var.f6075e.f5322a = false;
        yt2Var.f20004a = null;
    }

    /* JADX INFO: renamed from: B */
    public final void m11742B(gq0 gq0Var) {
        oq4.m8563C(gq0Var);
        if (this.f20004a == null) {
            this.f20004a = gq0Var.f20004a;
        }
        oq4.m8563C(this.f20004a);
        gq0 gq0Var2 = this.f20004a;
        gq0Var2.getClass();
        oq4.m8615y(this.f20004a == gq0Var2);
        if (this == gq0Var) {
            return;
        }
        gq0 gq0Var3 = gq0Var.f20004a;
        if (gq0Var3 != null) {
            gq0Var3.mo10581A(gq0Var);
        }
        int iM11743C = m11743C();
        ((ArrayList) gq0Var2.mo4259k()).set(iM11743C, gq0Var);
        gq0Var.f20004a = gq0Var2;
        gq0Var.f20005b = iM11743C;
        this.f20004a = null;
        gq0Var2.f6075e.m3835a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public final int m11743C() {
        fq0 fq0Var;
        gq0 gq0Var = this.f20004a;
        if (gq0Var != null) {
            fq0 fq0Var2 = gq0Var.f6075e;
            if (!fq0Var2.f5322a) {
                int size = fq0Var2.size();
                int i = 0;
                while (true) {
                    fq0Var = gq0Var.f6075e;
                    if (i >= size) {
                        break;
                    }
                    ((yt2) fq0Var.get(i)).f20005b = i;
                    i++;
                }
                fq0Var.f5322a = true;
            }
        }
        return this.f20005b;
    }

    /* JADX INFO: renamed from: a */
    public String mo6324a(String str) {
        oq4.m8561A(str);
        if (!mo4260n() || mo4254e().m11284k(str) == -1) {
            return "";
        }
        String strMo4255f = mo4255f();
        String strM11280g = mo4254e().m11280g(str);
        Pattern pattern = j74.f8250d;
        String strReplaceAll = pattern.matcher(strMo4255f).replaceAll("");
        String strReplaceAll2 = pattern.matcher(strM11280g).replaceAll("");
        try {
            try {
                return j74.m6353l(new URL(strReplaceAll), strReplaceAll2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strReplaceAll2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return j74.f8249c.matcher(strReplaceAll2).find() ? strReplaceAll2 : "";
        }
    }

    /* JADX INFO: renamed from: c */
    public String mo6325c(String str) {
        oq4.m8563C(str);
        if (!mo4260n()) {
            return "";
        }
        String strM11280g = mo4254e().m11280g(str);
        if (strM11280g.length() > 0) {
            return strM11280g;
        }
        return str.startsWith("abs:") ? mo6324a(str.substring(4)) : "";
    }

    /* JADX INFO: renamed from: d */
    public void mo6326d(String str, String str2) {
        un0 un0VarM11750w = m11750w();
        v93 v93Var = un0VarM11750w != null ? un0VarM11750w.f17088z.f19486c : v93.f17545c;
        v93Var.getClass();
        String strTrim = str.trim();
        if (!v93Var.f17548b) {
            strTrim = nz1.m7919y(strTrim);
        }
        C2998xf c2998xfMo4254e = mo4254e();
        int iM11284k = c2998xfMo4254e.m11284k(strTrim);
        if (iM11284k == -1) {
            c2998xfMo4254e.m11276a(strTrim, str2);
            return;
        }
        c2998xfMo4254e.f18926c[iM11284k] = str2;
        if (c2998xfMo4254e.f18925b[iM11284k].equals(strTrim)) {
            return;
        }
        c2998xfMo4254e.f18925b[iM11284k] = strTrim;
    }

    /* JADX INFO: renamed from: e */
    public abstract C2998xf mo4254e();

    public final boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: renamed from: f */
    public abstract String mo4255f();

    /* JADX INFO: renamed from: g */
    public final yt2 m11744g(int i) {
        return (yt2) mo4259k().get(i);
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo4256h();

    @Override // 
    /* JADX INFO: renamed from: i */
    public yt2 mo4257i() {
        yt2 yt2VarMo4258j = mo4258j(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(yt2VarMo4258j);
        while (!linkedList.isEmpty()) {
            yt2 yt2Var = (yt2) linkedList.remove();
            int iMo4256h = yt2Var.mo4256h();
            for (int i = 0; i < iMo4256h; i++) {
                List listMo4259k = yt2Var.mo4259k();
                yt2 yt2VarMo4258j2 = ((yt2) listMo4259k.get(i)).mo4258j(yt2Var);
                listMo4259k.set(i, yt2VarMo4258j2);
                linkedList.add(yt2VarMo4258j2);
            }
        }
        return yt2VarMo4258j;
    }

    /* JADX INFO: renamed from: j */
    public yt2 mo4258j(yt2 yt2Var) {
        un0 un0VarM11750w;
        try {
            yt2 yt2Var2 = (yt2) super.clone();
            yt2Var2.f20004a = (gq0) yt2Var;
            yt2Var2.f20005b = yt2Var == null ? 0 : m11743C();
            if (yt2Var == null && !(this instanceof un0) && (un0VarM11750w = m11750w()) != null) {
                un0 un0Var = new un0(un0VarM11750w.f6074d.f7129a, un0VarM11750w.mo4255f(), un0VarM11750w.f17088z);
                C2998xf c2998xf = un0VarM11750w.f6076f;
                if (c2998xf != null) {
                    un0Var.f6076f = c2998xf.clone();
                }
                un0Var.f17087y = un0VarM11750w.f17087y.clone();
                yt2Var2.f20004a = un0Var;
                ((ArrayList) un0Var.mo4259k()).add(yt2Var2);
            }
            return yt2Var2;
        } catch (CloneNotSupportedException e) {
            qg1.m9205m(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract List mo4259k();

    /* JADX INFO: renamed from: l */
    public final yt2 m11745l() {
        if (mo4256h() == 0) {
            return null;
        }
        return (yt2) mo4259k().get(0);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11746m(String str) {
        oq4.m8563C(str);
        if (!mo4260n()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (mo4254e().m11284k(strSubstring) != -1 && !mo6324a(strSubstring).isEmpty()) {
                return true;
            }
        }
        return mo4254e().m11284k(str) != -1;
    }

    /* JADX INFO: renamed from: n */
    public abstract boolean mo4260n();

    /* JADX INFO: renamed from: o */
    public final boolean m11747o(String str) {
        return mo4262t().equals(str);
    }

    /* JADX INFO: renamed from: p */
    public final gq0 m11748p() {
        do {
            this = this.m11749q();
            if (this == null) {
                return null;
            }
        } while (!(this instanceof gq0));
        return (gq0) this;
    }

    /* JADX INFO: renamed from: q */
    public final yt2 m11749q() {
        gq0 gq0Var = this.f20004a;
        if (gq0Var == null) {
            return null;
        }
        List listMo4259k = gq0Var.mo4259k();
        int iM11743C = m11743C() + 1;
        ArrayList arrayList = (ArrayList) listMo4259k;
        if (arrayList.size() > iM11743C) {
            return (yt2) arrayList.get(iM11743C);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public abstract String mo1588r();

    /* JADX INFO: renamed from: s */
    public abstract String mo4261s();

    /* JADX INFO: renamed from: t */
    public String mo4262t() {
        return mo1588r();
    }

    public String toString() {
        return mo10402u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [lx4] */
    /* JADX WARN: Type inference failed for: r3v2, types: [fu2] */
    /* JADX WARN: Type inference failed for: r3v3, types: [lx4, vf3] */
    /* JADX INFO: renamed from: u */
    public String mo10402u() {
        ?? lx4Var;
        StringBuilder sbM6343b = j74.m6343b();
        i15 i15VarM4792x = i15.m4792x(sbM6343b);
        un0 un0VarM11750w = m11750w();
        if (un0VarM11750w == null) {
            un0VarM11750w = new un0();
        }
        tn0 tn0Var = un0VarM11750w.f17087y;
        tn0Var.getClass();
        int i = 23;
        if (tn0Var.f16294c) {
            lx4Var = new vf3(this, i15VarM4792x, tn0Var, i);
            lx4Var.f17651y = false;
            for (yt2 yt2Var = this; yt2Var != null; yt2Var = yt2Var.f20004a) {
                if ((yt2Var instanceof gq0) && ((gq0) yt2Var).f6074d.m4899c(64)) {
                    lx4Var.f17651y = true;
                    break;
                }
            }
        } else {
            lx4Var = new lx4(this, i15VarM4792x, tn0Var, i);
        }
        lx4Var.m3899l(this);
        return j74.m6352k(sbM6343b);
    }

    /* JADX INFO: renamed from: v */
    public abstract void mo1589v(i15 i15Var, tn0 tn0Var);

    /* JADX INFO: renamed from: w */
    public final un0 m11750w() {
        while (this != null) {
            if (this instanceof un0) {
                return (un0) this;
            }
            this = this.f20004a;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public abstract gq0 mo4263x();

    /* JADX INFO: renamed from: y */
    public final yt2 m11751y() {
        if (this.f20004a == null || m11743C() <= 0) {
            return null;
        }
        return (yt2) ((ArrayList) this.f20004a.mo4259k()).get(this.f20005b - 1);
    }

    /* JADX INFO: renamed from: z */
    public final void m11752z() {
        gq0 gq0Var = this.f20004a;
        if (gq0Var != null) {
            gq0Var.mo10581A(this);
        }
    }
}
